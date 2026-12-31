package com.khxrva.yoru.sync;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.TreeSet;

public final class YoruSyncState {

    private static final double DAY = 24 * 60 * 60;
    private static final double EXPIRATION = 30 * DAY;
    private static final double STUCK_EXPIRATION = 2 * DAY;
    private static final double UPLOAD_DELAY = 20;
    private static final double ACK_DELAY = 5;
    private static final int MAX_EVENTS = 40;
    private static final int MAX_PACKET_SIZE = 40 * 1024;
    private static final int MAX_SEEN = 20000;

    public static final class Device {
        public String name;
        public String os;
        public int time;
        int cursor;
        int lastPost;
    }

    private static final class Post {
        String dev;
        int time;
        boolean processed;
    }

    private static final class Outgoing {
        JSONObject event;
        double notBefore;
    }

    private static final class Upload {
        int post;
        double date;
        double deadline;
        boolean needed;
        int attempts;
    }

    public final String dev;
    public final HashMap<String, Device> devices = new HashMap<>();
    private final TreeMap<Integer, Post> posts = new TreeMap<>();
    private final ArrayList<Outgoing> outbox = new ArrayList<>();
    private final HashMap<String, Upload> uploads = new HashMap<>();
    private final HashMap<String, Double> seen = new HashMap<>();
    private final HashMap<String, Double> arrivedMedia = new HashMap<>();
    private int highest;
    private double ackSince = -1;

    public YoruSyncState(String dev) {
        this.dev = dev;
    }

    static String messageKey(JSONObject event) {
        String chat = event.optString("chat");
        return chat.isEmpty() || !event.has("id") ? null : chat + ":" + event.optInt("id");
    }

    static String dedupeKey(JSONObject event) {
        String key = messageKey(event);
        if (key == null) {
            return null;
        }
        String type = event.optString("t");
        if ("del".equals(type)) {
            return "del:" + key;
        }
        if (!"edit".equals(type)) {
            return null;
        }
        StringBuilder dates = new StringBuilder();
        JSONArray edits = event.optJSONArray("edits");
        for (int i = 0; edits != null && i < edits.length(); i++) {
            JSONObject edit = edits.optJSONObject(i);
            dates.append(i == 0 ? "" : ",").append(edit == null ? 0 : edit.optInt("date"));
        }
        return "edit:" + key + ":" + dates;
    }

    private static boolean hasMedia(JSONObject event) {
        JSONObject media = event.optJSONObject("media");
        return media != null && media.optBoolean("has");
    }

    public int cursor() {
        for (Map.Entry<Integer, Post> entry : posts.entrySet()) {
            if (!entry.getValue().processed) {
                return Math.min(highest, entry.getKey() - 1);
            }
        }
        return highest;
    }

    public boolean hasWork() {
        return !outbox.isEmpty() || !uploads.isEmpty() || ackSince >= 0;
    }

    public int waitingCount() {
        return outbox.size();
    }

    public void announce(double now) {
        ackSince = now - ACK_DELAY;
    }

    public boolean isProcessed(int postId) {
        Post post = posts.get(postId);
        return post != null && post.processed;
    }

    private HashMap<String, Device> activeDevices(double now) {
        HashMap<String, Device> result = new HashMap<>();
        for (Map.Entry<String, Device> entry : devices.entrySet()) {
            if (entry.getValue().time > now - EXPIRATION) {
                result.put(entry.getKey(), entry.getValue());
            }
        }
        return result;
    }

    private void register(int postId, String author, int time, boolean processed) {
        Post post = new Post();
        post.dev = author;
        post.time = time;
        post.processed = processed;
        posts.put(postId, post);
        highest = Math.max(highest, postId);
    }

    public void passed(int postId) {
        highest = Math.max(highest, postId);
    }

    public void waiting(int postId, int time) {
        register(postId, null, time, false);
    }

    public void finish(List<Integer> postIds) {
        for (int postId : postIds) {
            Post post = posts.get(postId);
            if (post != null) {
                post.processed = true;
            }
        }
    }

    public void enqueue(JSONObject event, double now) {
        double delay = 0;
        String key = dedupeKey(event);
        if (key != null) {
            if (seen.containsKey(key)) {
                return;
            }
            for (Outgoing item : outbox) {
                if (key.equals(dedupeKey(item.event))) {
                    return;
                }
            }
            TreeSet<String> order = new TreeSet<>(activeDevices(now).keySet());
            order.add(dev);
            delay = 3 + 5 * order.headSet(dev).size();
        } else {
            for (Outgoing item : outbox) {
                if (item.event.optString("t").equals(event.optString("t")) && item.event.optString("k").equals(event.optString("k")) && item.event.optString("to").equals(event.optString("to"))) {
                    return;
                }
            }
        }
        Outgoing item = new Outgoing();
        item.event = event;
        item.notBefore = now + delay;
        outbox.add(item);
    }

    public void request(String key, String from, double now) {
        if (arrivedMedia.containsKey(key)) {
            return;
        }
        try {
            enqueue(new JSONObject().put("t", "need").put("k", key).put("to", from), now);
        } catch (JSONException ignored) {
        }
    }

    public ArrayList<JSONObject> receive(JSONObject packet, List<Integer> postIds, double now) {
        ArrayList<JSONObject> result = new ArrayList<>();
        String author = packet.optString("dev");
        int time = packet.optInt("time");
        JSONArray events = packet.optJSONArray("ev");
        int count = events == null ? 0 : events.length();
        boolean mine = author.equals(dev);
        int lastPost = Collections.max(postIds);
        for (int postId : postIds) {
            register(postId, author, time, mine);
        }
        if (mine) {
            for (int i = 0; i < count; i++) {
                JSONObject event = events.optJSONObject(i);
                if (event != null && "del".equals(event.optString("t")) && hasMedia(event) && messageKey(event) != null) {
                    Upload previous = uploads.get(messageKey(event));
                    Upload upload = new Upload();
                    upload.post = lastPost;
                    upload.date = now;
                    upload.deadline = now + UPLOAD_DELAY;
                    upload.needed = previous != null && previous.needed;
                    uploads.put(messageKey(event), upload);
                }
            }
            return result;
        }
        for (int i = 0; i < count; i++) {
            JSONObject event = events.optJSONObject(i);
            if (event != null && "bye".equals(event.optString("t"))) {
                devices.remove(author);
                finish(postIds);
                return result;
            }
        }
        Device known = devices.get(author);
        if (known == null || known.lastPost <= lastPost) {
            Device device = new Device();
            device.name = packet.optString("name");
            device.os = packet.optString("os");
            device.time = time;
            device.cursor = packet.optInt("cur");
            device.lastPost = lastPost;
            devices.put(author, device);
        }
        for (int i = 0; i < count; i++) {
            JSONObject event = events.optJSONObject(i);
            if (event == null) {
                continue;
            }
            if ("need".equals(event.optString("t"))) {
                String key = event.optString("k");
                if (dev.equals(event.optString("to")) && !key.isEmpty()) {
                    Upload upload = uploads.get(key);
                    if (upload == null) {
                        upload = new Upload();
                        upload.date = now;
                        upload.deadline = now;
                        uploads.put(key, upload);
                    }
                    upload.needed = true;
                }
                continue;
            }
            String key = dedupeKey(event);
            if (key == null) {
                continue;
            }
            outbox.removeIf(item -> key.equals(dedupeKey(item.event)));
            if (!seen.containsKey(key)) {
                markSeen(key, now);
                result.add(event);
            }
        }
        HashMap<String, Device> others = activeDevices(now);
        uploads.values().removeIf(upload -> {
            if (upload.needed || others.isEmpty() || upload.post == 0) {
                return false;
            }
            for (Device device : others.values()) {
                if (device.cursor < upload.post) {
                    return false;
                }
            }
            return true;
        });
        if (count > 0 && ackSince < 0) {
            ackSince = now;
        }
        return result;
    }

    public boolean receiveMedia(JSONObject header, int postId, int time, double now) {
        String author = header.optString("dev");
        String key = header.optString("k");
        boolean mine = author.equals(dev);
        register(postId, author, time, mine);
        uploads.remove(key);
        arrivedMedia.put(key, now);
        outbox.removeIf(item -> "need".equals(item.event.optString("t")) && key.equals(item.event.optString("k")));
        if (!mine && ackSince < 0) {
            ackSince = now;
        }
        return !mine;
    }

    private void markSeen(String key, double now) {
        seen.put(key, now);
        if (seen.size() > MAX_SEEN) {
            ArrayList<Map.Entry<String, Double>> entries = new ArrayList<>(seen.entrySet());
            entries.sort(Map.Entry.comparingByValue());
            for (int i = 0; i < MAX_SEEN / 4; i++) {
                seen.remove(entries.get(i).getKey());
            }
        }
    }

    public JSONObject nextPacket(String name, String os, double now) {
        ArrayList<Outgoing> candidates = new ArrayList<>();
        for (Outgoing item : outbox) {
            if (item.notBefore <= now) {
                candidates.add(item);
            }
        }
        candidates.sort(Comparator.<Outgoing>comparingInt(item -> dedupeKey(item.event) == null ? 0 : 1).thenComparingDouble(item -> item.notBefore));
        JSONArray ready = new JSONArray();
        int size = 0;
        for (int i = 0; i < Math.min(candidates.size(), MAX_EVENTS); i++) {
            JSONObject event = candidates.get(i).event;
            size += event.toString().getBytes(StandardCharsets.UTF_8).length;
            if (size > MAX_PACKET_SIZE && ready.length() > 0) {
                break;
            }
            ready.put(event);
        }
        if (ready.length() == 0 && (ackSince < 0 || now < ackSince + ACK_DELAY)) {
            return null;
        }
        ackSince = -1;
        return packet(name, os, now, ready);
    }

    public JSONObject byePacket(String name, String os, double now) {
        try {
            return packet(name, os, now, new JSONArray().put(new JSONObject().put("t", "bye")));
        } catch (JSONException e) {
            return null;
        }
    }

    private JSONObject packet(String name, String os, double now, JSONArray events) {
        try {
            return new JSONObject().put("v", 1).put("dev", dev).put("name", name).put("os", os).put("time", (int) now).put("cur", cursor()).put("ev", events);
        } catch (JSONException e) {
            return null;
        }
    }

    private static boolean contains(JSONObject packet, JSONObject event) {
        JSONArray events = packet.optJSONArray("ev");
        for (int i = 0; events != null && i < events.length(); i++) {
            if (events.opt(i) == event) {
                return true;
            }
        }
        return false;
    }

    public void sent(JSONObject packet, double now) {
        outbox.removeIf(item -> {
            if (!contains(packet, item.event)) {
                return false;
            }
            String key = dedupeKey(item.event);
            if (key != null) {
                markSeen(key, now);
            }
            return true;
        });
    }

    public void failed(JSONObject packet, double now) {
        ackSince = now + 25;
        for (Outgoing item : outbox) {
            if (contains(packet, item.event)) {
                item.notBefore = now + 30;
            }
        }
    }

    public String nextUpload(double now) {
        boolean hasOthers = !activeDevices(now).isEmpty();
        String result = null;
        double date = 0;
        for (Map.Entry<String, Upload> entry : uploads.entrySet()) {
            Upload upload = entry.getValue();
            boolean ready = hasOthers && upload.deadline <= now || upload.needed && upload.attempts == 0;
            if (ready && (result == null || upload.date < date)) {
                result = entry.getKey();
                date = upload.date;
            }
        }
        return result;
    }

    public void uploaded(String key) {
        uploads.remove(key);
    }

    public void uploadFailed(String key, double now) {
        Upload upload = uploads.get(key);
        if (upload == null) {
            return;
        }
        upload.attempts++;
        upload.deadline = now + 60 * upload.attempts;
        if (upload.attempts >= 6) {
            uploads.remove(key);
        }
    }

    public ArrayList<Integer> removablePosts(double now) {
        HashMap<String, Device> others = activeDevices(now);
        HashMap<String, Integer> latest = new HashMap<>();
        for (Map.Entry<Integer, Post> entry : posts.entrySet()) {
            String author = entry.getValue().dev;
            if (author != null && (author.equals(dev) || others.containsKey(author))) {
                latest.merge(author, entry.getKey(), Math::max);
            }
        }
        int cursor = cursor();
        ArrayList<Integer> result = new ArrayList<>();
        for (Map.Entry<Integer, Post> entry : posts.entrySet()) {
            int id = entry.getKey();
            String author = entry.getValue().dev;
            if (author == null || Integer.valueOf(id).equals(latest.get(author))) {
                continue;
            }
            if (entry.getValue().time < now - EXPIRATION) {
                result.add(id);
                continue;
            }
            boolean waits = others.isEmpty() || id > cursor;
            for (Map.Entry<String, Device> other : others.entrySet()) {
                waits = waits || !other.getKey().equals(author) && other.getValue().cursor < id;
            }
            if (!waits) {
                result.add(id);
            }
        }
        return result;
    }

    public void removed(List<Integer> postIds) {
        for (int postId : postIds) {
            posts.remove(postId);
        }
    }

    public void expire(double now) {
        for (Post post : posts.values()) {
            if (!post.processed && post.time < now - (post.dev == null ? STUCK_EXPIRATION : EXPIRATION)) {
                post.processed = true;
            }
        }
        uploads.values().removeIf(upload -> upload.date <= now - EXPIRATION);
        arrivedMedia.values().removeIf(date -> date <= now - EXPIRATION);
    }

    public String serialize() {
        try {
            JSONObject deviceValues = new JSONObject();
            for (Map.Entry<String, Device> entry : devices.entrySet()) {
                Device device = entry.getValue();
                deviceValues.put(entry.getKey(), new JSONObject().put("name", device.name).put("os", device.os).put("time", device.time).put("cursor", device.cursor).put("lastPost", device.lastPost));
            }
            JSONObject postValues = new JSONObject();
            for (Map.Entry<Integer, Post> entry : posts.entrySet()) {
                Post post = entry.getValue();
                postValues.put(String.valueOf(entry.getKey()), new JSONObject().putOpt("dev", post.dev).put("time", post.time).put("processed", post.processed));
            }
            JSONArray outboxValues = new JSONArray();
            for (Outgoing item : outbox) {
                outboxValues.put(new JSONObject().put("event", item.event).put("notBefore", item.notBefore));
            }
            JSONObject uploadValues = new JSONObject();
            for (Map.Entry<String, Upload> entry : uploads.entrySet()) {
                Upload upload = entry.getValue();
                uploadValues.put(entry.getKey(), new JSONObject().put("post", upload.post).put("date", upload.date).put("deadline", upload.deadline).put("needed", upload.needed).put("attempts", upload.attempts));
            }
            return new JSONObject().put("dev", dev).put("highest", highest).put("ackSince", ackSince).put("devices", deviceValues).put("posts", postValues).put("outbox", outboxValues).put("uploads", uploadValues).put("seen", new JSONObject(seen)).put("arrivedMedia", new JSONObject(arrivedMedia)).toString();
        } catch (JSONException e) {
            return null;
        }
    }

    public static YoruSyncState parse(String text) {
        try {
            JSONObject value = new JSONObject(text);
            YoruSyncState result = new YoruSyncState(value.getString("dev"));
            result.highest = value.getInt("highest");
            result.ackSince = value.getDouble("ackSince");
            JSONObject deviceValues = value.getJSONObject("devices");
            for (Iterator<String> i = deviceValues.keys(); i.hasNext(); ) {
                String key = i.next();
                JSONObject item = deviceValues.getJSONObject(key);
                Device device = new Device();
                device.name = item.optString("name");
                device.os = item.optString("os");
                device.time = item.getInt("time");
                device.cursor = item.getInt("cursor");
                device.lastPost = item.getInt("lastPost");
                result.devices.put(key, device);
            }
            JSONObject postValues = value.getJSONObject("posts");
            for (Iterator<String> i = postValues.keys(); i.hasNext(); ) {
                String key = i.next();
                JSONObject item = postValues.getJSONObject(key);
                Post post = new Post();
                post.dev = item.has("dev") ? item.getString("dev") : null;
                post.time = item.getInt("time");
                post.processed = item.getBoolean("processed");
                result.posts.put(Integer.parseInt(key), post);
            }
            JSONArray outboxValues = value.getJSONArray("outbox");
            for (int i = 0; i < outboxValues.length(); i++) {
                Outgoing item = new Outgoing();
                item.event = outboxValues.getJSONObject(i).getJSONObject("event");
                item.notBefore = outboxValues.getJSONObject(i).getDouble("notBefore");
                result.outbox.add(item);
            }
            JSONObject uploadValues = value.getJSONObject("uploads");
            for (Iterator<String> i = uploadValues.keys(); i.hasNext(); ) {
                String key = i.next();
                JSONObject item = uploadValues.getJSONObject(key);
                Upload upload = new Upload();
                upload.post = item.getInt("post");
                upload.date = item.getDouble("date");
                upload.deadline = item.getDouble("deadline");
                upload.needed = item.getBoolean("needed");
                upload.attempts = item.getInt("attempts");
                result.uploads.put(key, upload);
            }
            readDates(value.getJSONObject("seen"), result.seen);
            readDates(value.getJSONObject("arrivedMedia"), result.arrivedMedia);
            return result;
        } catch (JSONException | NumberFormatException e) {
            return null;
        }
    }

    private static void readDates(JSONObject source, HashMap<String, Double> target) throws JSONException {
        for (Iterator<String> i = source.keys(); i.hasNext(); ) {
            String key = i.next();
            target.put(key, source.getDouble(key));
        }
    }
}
