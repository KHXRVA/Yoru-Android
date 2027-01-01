package com.khxrva.yoru.sync;

import android.app.Activity;
import android.content.SharedPreferences;
import android.os.Build;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.AtomicFile;

import com.radolyn.ayugram.AyuGhostConfig;
import com.radolyn.ayugram.database.entities.DeletedMessage;
import com.radolyn.ayugram.database.entities.EditedMessage;

import org.json.JSONException;
import org.json.JSONObject;
import com.khxrva.yoru.remote.YoruRemote;

import org.telegram.messenger.AndroidUtilities;
import org.telegram.messenger.ApplicationLoader;
import org.telegram.messenger.ChatObject;
import org.telegram.messenger.DispatchQueue;
import org.telegram.messenger.FileLoader;
import org.telegram.messenger.FileLog;
import org.telegram.messenger.LocaleController;
import org.telegram.messenger.MessagesController;
import org.telegram.messenger.NotificationCenter;
import org.telegram.messenger.NotificationsController;
import org.telegram.messenger.R;
import org.telegram.messenger.UserConfig;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.*;

import java.io.DataInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.security.GeneralSecurityException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.function.Consumer;

public final class YoruSyncEngine implements NotificationCenter.NotificationCenterDelegate {

    public static final int DID_CHANGE = 6990;

    public static final int PROBLEM_NONE = 0;
    public static final int PROBLEM_CHANNEL = 1;
    public static final int PROBLEM_UNREADABLE = 2;

    private static final int PACKET_DELAY = 12;
    private static final int MEDIA_DELAY = 30;
    private static final long MAX_FILE_SIZE = 2_000_000_000L;
    private static final long ACTIVE_POLL_INTERVAL = 60_000;
    private static final long BACKGROUND_POLL_INTERVAL = 15 * 60_000;
    private static final long DOWNLOAD_TIMEOUT = 60 * 60_000;
    private static final long PACKET_TIMEOUT = 60_000;
    private static final int MAX_KEPT_PACKETS = 100;

    private static final YoruSyncEngine[] ENGINES = new YoruSyncEngine[UserConfig.MAX_ACCOUNT_COUNT];

    public static final class Status {
        public boolean on;
        public String key;
        public long channelId;
        public int megabytes;
        public int received;
        public int waiting;
        public int lastSync;
        public int problem;
        public final ArrayList<YoruSyncState.Device> devices = new ArrayList<>();
    }

    private static final class Download {
        int postId;
        String key;
        TLRPC.Document document;
    }

    private static final class Need {
        String key;
        String dev;
    }

    private final int account;
    private final DispatchQueue queue;
    private final Runnable tickRunnable = this::tick;

    private long userId;
    private YoruSyncKey key;
    private YoruSyncCodec codec;
    private YoruSyncState state;
    private TLGen_InputPeer inputPeer;
    private int generation;
    private int problem;
    private long lastPoll;
    private long lastResolve;
    private long lastRemoval;
    private boolean needsPoll;
    private boolean polling;
    private boolean sending;
    private boolean uploading;
    private boolean downloading;
    private final ArrayList<Download> downloads = new ArrayList<>();
    private final HashMap<Integer, byte[]> packets = new HashMap<>();
    private volatile long channelId;
    private volatile long hiddenChannelId;
    private volatile Status status = new Status();

    private YoruSyncEngine(int account) {
        this.account = account;
        this.queue = new DispatchQueue("yoruSync" + account);
        AndroidUtilities.runOnUIThread(() -> NotificationCenter.getInstance(account).addObserver(this, NotificationCenter.didReceiveNewMessages));
    }

    public static YoruSyncEngine getInstance(int account) {
        synchronized (ENGINES) {
            if (ENGINES[account] == null) {
                ENGINES[account] = new YoruSyncEngine(account);
            }
            return ENGINES[account];
        }
    }

    public static void start(int account) {
        YoruSyncEngine engine = getInstance(account);
        long userId = UserConfig.getInstance(account).getClientUserId();
        YoruSyncKey key = userId == 0 ? null : YoruSyncKey.parse(preferences(userId).getString("key", null));
        engine.hiddenChannelId = key == null ? 0 : key.channelId;
        engine.queue.postRunnable(engine::load);
    }

    public static long hiddenDialogId(int account) {
        YoruSyncEngine engine;
        synchronized (ENGINES) {
            engine = ENGINES[account];
        }
        return engine == null ? 0 : -engine.hiddenChannelId;
    }

    public static boolean isChannel(int account, long dialogId) {
        if (dialogId >= 0) {
            return false;
        }
        YoruSyncEngine engine;
        synchronized (ENGINES) {
            engine = ENGINES[account];
        }
        return engine != null && engine.channelId != 0 && engine.channelId == -dialogId;
    }

    public static void deleted(int account, TLRPC.Message message, DeletedMessage saved) {
        YoruSyncEngine engine = getInstance(account);
        if (engine.channelId != 0) {
            engine.queue.postRunnable(() -> engine.enqueue(YoruSyncMessages.deletedEvent(account, message, saved, engine.maxFileSize())));
        }
    }

    public static void edited(int account, TLRPC.Message message, EditedMessage revision) {
        YoruSyncEngine engine = getInstance(account);
        if (engine.channelId != 0) {
            engine.queue.postRunnable(() -> engine.enqueue(YoruSyncMessages.editedEvent(account, message, revision)));
        }
    }

    @Override
    public void didReceivedNotification(int id, int account, Object... args) {
        if (id == NotificationCenter.didReceiveNewMessages && channelId != 0 && (Long) args[0] == -channelId) {
            syncNow();
        }
    }

    private static double now() {
        return System.currentTimeMillis() / 1000.0;
    }

    private static String deviceName() {
        String maker = Build.MANUFACTURER == null ? "" : Build.MANUFACTURER;
        String model = Build.MODEL == null ? "Android" : Build.MODEL;
        return model.toLowerCase().startsWith(maker.toLowerCase()) ? model : maker + " " + model;
    }

    private SharedPreferences preferences() {
        return preferences(userId);
    }

    private static SharedPreferences preferences(long userId) {
        return ApplicationLoader.applicationContext.getSharedPreferences("yoru_sync_" + userId, Activity.MODE_PRIVATE);
    }

    private AtomicFile stateFile() {
        return new AtomicFile(new File(ApplicationLoader.applicationContext.getNoBackupFilesDir(), "yoru-sync-" + userId + ".json"));
    }

    private void load() {
        userId = UserConfig.getInstance(account).getClientUserId();
        state = null;
        if (userId != 0) {
            try {
                state = YoruSyncState.parse(new String(stateFile().readFully(), StandardCharsets.UTF_8));
            } catch (IOException ignored) {
            }
        }
        restart();
    }

    private void saveState() {
        AtomicFile file = stateFile();
        if (state == null) {
            file.delete();
            return;
        }
        String text = state.serialize();
        if (text == null) {
            return;
        }
        FileOutputStream stream = null;
        try {
            stream = file.startWrite();
            stream.write(text.getBytes(StandardCharsets.UTF_8));
            file.finishWrite(stream);
        } catch (IOException e) {
            FileLog.e(e);
            if (stream != null) {
                file.failWrite(stream);
            }
        }
    }

    private void restart() {
        generation++;
        queue.cancelRunnable(tickRunnable);
        inputPeer = null;
        problem = PROBLEM_NONE;
        lastPoll = lastResolve = lastRemoval = 0;
        polling = sending = uploading = downloading = false;
        downloads.clear();
        packets.clear();
        key = userId == 0 ? null : YoruSyncKey.parse(preferences().getString("key", null));
        codec = null;
        channelId = 0;
        if (key != null && key.accountId == userId && preferences().getBoolean("on", false)) {
            try {
                codec = new YoruSyncCodec(key);
                channelId = key.channelId;
            } catch (GeneralSecurityException e) {
                FileLog.e(e);
            }
        }
        if (codec != null) {
            if (state == null) {
                state = new YoruSyncState(YoruSyncKey.randomId());
                state.announce(now());
                saveState();
            }
            needsPoll = true;
            queue.postRunnable(tickRunnable);
        }
        long hidden = key == null ? 0 : key.channelId;
        if (hiddenChannelId != hidden) {
            hiddenChannelId = hidden;
            AndroidUtilities.runOnUIThread(() -> MessagesController.getInstance(account).updateSyncChannelVisibility());
        }
        updateStatus();
    }

    private void updateStatus() {
        Status result = new Status();
        if (key != null) {
            SharedPreferences preferences = preferences();
            result.on = codec != null;
            result.key = key.text();
            result.channelId = key.channelId;
            result.megabytes = preferences.getInt("megabytes", 0);
            result.received = preferences.getInt("received", 0);
            result.lastSync = preferences.getInt("lastSync", 0);
            result.problem = result.on ? problem : PROBLEM_NONE;
            if (result.on && state != null) {
                YoruSyncState.Device own = new YoruSyncState.Device();
                own.name = deviceName();
                result.devices.add(own);
                ArrayList<YoruSyncState.Device> others = new ArrayList<>(state.devices.values());
                others.sort((a, b) -> Integer.compare(b.time, a.time));
                result.devices.addAll(others);
                result.waiting = state.waitingCount() + downloads.size();
            }
        }
        status = result;
        AndroidUtilities.runOnUIThread(() -> NotificationCenter.getInstance(account).postNotificationName(DID_CHANGE));
    }

    public Status getStatus() {
        return status;
    }

    public boolean accepts(String text) {
        YoruSyncKey value = YoruSyncKey.parse(text);
        return value != null && value.accountId == UserConfig.getInstance(account).getClientUserId();
    }

    public String savedKey() {
        long id = UserConfig.getInstance(account).getClientUserId();
        YoruSyncKey saved = id == 0 ? null : YoruSyncKey.parse(preferences(id).getString("key", null));
        return saved == null ? null : saved.text();
    }

    public boolean connect(String text) {
        YoruSyncKey value = YoruSyncKey.parse(text);
        if (value == null || value.accountId != UserConfig.getInstance(account).getClientUserId()) {
            return false;
        }
        queue.postRunnable(() -> {
            userId = value.accountId;
            preferences().edit().clear().putString("key", value.text()).putBoolean("on", true).commit();
            state = null;
            restart();
        });
        return true;
    }

    public void createChannel(Consumer<Boolean> done) {
        TLMethod_channels_createChannel request = new TLMethod_channels_createChannel();
        request.broadcast = true;
        request.title = "Yoru Sync";
        request.about = LocaleController.getString(R.string.YoruSyncChannelAbout);
        ConnectionsManager.getInstance(account).sendRequest(request, (response, error) -> AndroidUtilities.runOnUIThread(() -> {
            TLGen_Chat chat = null;
            if (response instanceof TLGen_Updates updates) {
                MessagesController.getInstance(account).processUpdates(updates, false);
                for (TLGen_Chat item : updates.chats) {
                    if (ChatObject.isChannel(item)) {
                        chat = item;
                    }
                }
            }
            if (chat == null) {
                done.accept(false);
                return;
            }
            MessagesController.getInstance(account).putChat(chat, false);
            useChannel(chat);
            long dialogId = -chat.id;
            NotificationsController.getInstance(account).setDialogNotificationsSettings(dialogId, 0, NotificationsController.SETTING_MUTE_FOREVER);
            AndroidUtilities.runOnUIThread(() -> MessagesController.getInstance(account).addDialogToFolder(dialogId, 1, -1, 0), 1500);
            done.accept(true);
        }));
    }

    public void useChannel(TLGen_Chat chat) {
        connect(YoruSyncKey.create(UserConfig.getInstance(account).getClientUserId(), chat.id, chat.access_hash).text());
    }

    public void setOn(boolean value) {
        queue.postRunnable(() -> {
            if (key != null && value != (codec != null)) {
                preferences().edit().putBoolean("on", value).commit();
                restart();
            }
        });
    }

    public void setMegabytes(int value) {
        queue.postRunnable(() -> {
            if (key != null) {
                preferences().edit().putInt("megabytes", value).apply();
                updateStatus();
            }
        });
    }

    public void syncNow() {
        queue.postRunnable(() -> {
            needsPoll = true;
            tick();
        });
    }

    public void disconnect() {
        queue.postRunnable(() -> {
            if (codec != null && state != null && inputPeer != null) {
                try {
                    sendPacket(state.byePacket(deviceName(), "android", now()), true, ignored -> {
                    });
                } catch (GeneralSecurityException e) {
                    FileLog.e(e);
                }
            }
            if (userId != 0) {
                preferences().edit().clear().commit();
                state = null;
                saveState();
            }
            restart();
        });
    }

    private long maxFileSize() {
        int megabytes = userId == 0 ? -1 : preferences().getInt("megabytes", 0);
        return megabytes < 0 ? 0 : megabytes == 0 ? MAX_FILE_SIZE : Math.min(MAX_FILE_SIZE, megabytes * 1024L * 1024L);
    }

    private void enqueue(JSONObject event) {
        if (event == null || codec == null || state == null) {
            return;
        }
        state.enqueue(event, now());
        saveState();
        needsPoll = true;
        updateStatus();
        tick();
    }

    private void tick() {
        queue.cancelRunnable(tickRunnable);
        if (codec == null || state == null) {
            return;
        }
        if (UserConfig.getInstance(account).getClientUserId() != userId) {
            load();
            return;
        }
        if (YoruRemote.isOff(YoruRemote.Feature.SYNC)) {
            queue.postRunnable(tickRunnable, 60_000);
            return;
        }
        long clock = SystemClock.elapsedRealtime();
        if (inputPeer == null) {
            resolveChannel(clock);
        } else {
            long interval = ApplicationLoader.mainInterfacePaused ? BACKGROUND_POLL_INTERVAL : ACTIVE_POLL_INTERVAL;
            if (!polling && (needsPoll || lastPoll == 0 || clock - lastPoll > interval)) {
                poll(clock);
            }
            if (!polling) {
                double now = now();
                if (!sending) {
                    sendNext(now);
                }
                String upload = uploading ? null : state.nextUpload(now);
                if (upload != null) {
                    upload(upload);
                }
                downloadNext();
                if (lastRemoval == 0 || clock - lastRemoval > 10_000) {
                    lastRemoval = clock;
                    state.expire(now);
                    removePosts(now);
                }
            }
        }
        boolean busy = inputPeer == null || needsPoll || polling || sending || uploading || downloading || !downloads.isEmpty() || state.hasWork();
        queue.postRunnable(tickRunnable, problem == PROBLEM_CHANNEL ? 30_000 : busy ? 1000 : 60_000);
    }

    private void request(TLMethod<?> request, Consumer<TLObject> done) {
        int current = generation;
        ConnectionsManager.getInstance(account).sendRequest(request, (response, error) -> queue.postRunnable(() -> {
            if (generation == current) {
                done.accept(error == null ? response : null);
            }
        }));
    }

    private void resolveChannel(long clock) {
        if (polling || lastResolve != 0 && clock - lastResolve < (problem == PROBLEM_NONE ? 1000 : 30_000)) {
            return;
        }
        lastResolve = clock;
        polling = true;
        TLGen_InputChannel_inputChannel channel = new TLGen_InputChannel_inputChannel();
        channel.channel_id = key.channelId;
        channel.access_hash = key.accessHash;
        TLMethod_channels_getChannels request = new TLMethod_channels_getChannels();
        request.id.add(channel);
        request(request, response -> {
            polling = false;
            problem = PROBLEM_CHANNEL;
            if (response instanceof TLGen_messages_Chats chats) {
                for (TLGen_Chat chat : chats.chats) {
                    if (chat.id == key.channelId && !(chat instanceof TLGen_Chat_channelForbidden) && !ChatObject.isNotInChat(chat)) {
                        AndroidUtilities.runOnUIThread(() -> MessagesController.getInstance(account).putChat(chat, false));
                        TLGen_InputPeer_inputPeerChannel peer = new TLGen_InputPeer_inputPeerChannel();
                        peer.channel_id = key.channelId;
                        peer.access_hash = key.accessHash;
                        inputPeer = peer;
                        problem = PROBLEM_NONE;
                        needsPoll = true;
                    }
                }
            }
            updateStatus();
            tick();
        });
    }

    private void poll(long clock) {
        polling = true;
        needsPoll = false;
        lastPoll = clock;
        loadPosts(state.cursor(), new ArrayList<>());
    }

    private void loadPosts(int from, ArrayList<Need> needs) {
        TLMethod_messages_getHistory request = new TLMethod_messages_getHistory();
        request.peer = inputPeer;
        request.offset_id = from + 1;
        request.add_offset = -100;
        request.limit = 100;
        request.min_id = from;
        request(request, response -> {
            if (!(response instanceof TLGen_messages_Messages messages)) {
                finishPoll(needs, false);
                return;
            }
            ArrayList<TLRPC.Message> posts = new ArrayList<>();
            for (TLRPC.Message message : messages.messages) {
                if (message instanceof TLRPC.TL_message && message.id > from) {
                    posts.add(message);
                }
            }
            posts.sort((a, b) -> Integer.compare(a.id, b.id));
            process(posts, 0, needs, () -> {
                if (posts.size() >= 50) {
                    loadPosts(posts.get(posts.size() - 1).id, needs);
                } else {
                    finishPoll(needs, true);
                }
            });
        });
    }

    private void process(ArrayList<TLRPC.Message> posts, int from, ArrayList<Need> needs, Runnable done) {
        for (int i = from; i < posts.size(); i++) {
            TLRPC.Message message = posts.get(i);
            if (state.isProcessed(message.id)) {
                continue;
            }
            byte[] packet = packets.get(message.id);
            TLRPC.Document document = message.media == null ? null : message.media.document;
            if (packet == null && document != null && YoruSyncCodec.isPacketFile(FileLoader.getDocumentFileName(document), document.size)) {
                int next = i + 1;
                loadPacket(document, data -> {
                    if (data == null) {
                        state.waiting(message.id, message.date);
                    } else {
                        process(message, codec.decodeFile(data, message.id), needs);
                        keepPacket(message.id, data);
                    }
                    process(posts, next, needs, done);
                });
                return;
            }
            process(message, packet == null ? codec.decode(message.message, message.id) : codec.decodeFile(packet, message.id), needs);
        }
        done.run();
    }

    private void keepPacket(int postId, byte[] data) {
        if (state.isProcessed(postId)) {
            return;
        }
        if (packets.size() >= MAX_KEPT_PACKETS) {
            packets.clear();
        }
        packets.put(postId, data);
    }

    private void loadPacket(TLRPC.Document document, Consumer<byte[]> done) {
        int current = generation;
        loadFile(document, FileLoader.PRIORITY_HIGH, PACKET_TIMEOUT, file -> queue.postRunnable(() -> {
            byte[] data = file == null ? null : readPacket(file);
            if (generation == current) {
                done.accept(data);
            }
        }));
    }

    private static byte[] readPacket(File file) {
        try (DataInputStream input = new DataInputStream(new FileInputStream(file))) {
            long size = file.length();
            if (size > YoruSyncCodec.MAX_PACKET_SIZE) {
                return null;
            }
            byte[] data = new byte[(int) size];
            input.readFully(data);
            return data;
        } catch (IOException e) {
            FileLog.e(e);
            return null;
        } finally {
            delete(file);
        }
    }

    private static void delete(File file) {
        if (file.exists() && !file.delete()) {
            file.deleteOnExit();
        }
    }

    private void finishPoll(ArrayList<Need> needs, boolean success) {
        polling = false;
        double now = now();
        for (Need need : needs) {
            state.request(need.key, need.dev, now);
        }
        if (success) {
            preferences().edit().putInt("lastSync", (int) now).apply();
        } else {
            inputPeer = null;
            problem = PROBLEM_CHANNEL;
        }
        saveState();
        updateStatus();
        tick();
    }

    private void process(TLRPC.Message message, YoruSyncCodec.Post post, ArrayList<Need> needs) {
        double now = now();
        switch (post.kind) {
            case FOREIGN:
                state.passed(message.id);
                break;
            case PARTIAL:
                state.waiting(message.id, message.date);
                break;
            case UNREADABLE:
                state.waiting(message.id, message.date);
                problem = PROBLEM_UNREADABLE;
                break;
            case MEDIA:
                if (state.receiveMedia(post.value, message.id, message.date, now)) {
                    TLRPC.Document document = message.media == null ? null : message.media.document;
                    if (document == null) {
                        state.finish(List.of(message.id));
                        break;
                    }
                    for (Download download : downloads) {
                        if (download.postId == message.id) {
                            return;
                        }
                    }
                    Download download = new Download();
                    download.postId = message.id;
                    download.key = post.value.optString("k");
                    download.document = document;
                    downloads.add(download);
                }
                break;
            case PACKET:
                problem = PROBLEM_NONE;
                ArrayList<JSONObject> events = state.receive(post.value, post.postIds, now);
                int applied = 0;
                for (JSONObject event : events) {
                    try {
                        if (!YoruSyncMessages.apply(account, event)) {
                            continue;
                        }
                        applied++;
                        JSONObject media = event.optJSONObject("media");
                        if (media != null && media.optBoolean("has") && media.optLong("size") <= maxFileSize()) {
                            Need need = new Need();
                            need.key = YoruSyncState.messageKey(event);
                            need.dev = post.value.optString("dev");
                            DeletedMessage saved = YoruSyncMessages.saved(account, need.key);
                            if (saved != null && YoruSyncMessages.mediaFile(account, saved) == null) {
                                needs.add(need);
                            }
                        }
                    } catch (Exception e) {
                        FileLog.e(e);
                    }
                }
                state.finish(post.postIds);
                if (applied > 0) {
                    preferences().edit().putInt("received", preferences().getInt("received", 0) + applied).apply();
                }
                break;
        }
    }

    private void sendNext(double now) {
        JSONObject packet = state.nextPacket(deviceName(), "android", now);
        if (packet == null) {
            return;
        }
        sending = true;
        int current = generation;
        Consumer<Boolean> done = success -> {
            if (generation != current) {
                return;
            }
            sending = false;
            if (success) {
                state.sent(packet, now());
                needsPoll = true;
            } else {
                state.failed(packet, now());
            }
            saveState();
            updateStatus();
            tick();
        };
        try {
            sendPacket(packet, false, done);
        } catch (GeneralSecurityException e) {
            FileLog.e(e);
            sending = false;
            state.failed(packet, now);
        }
    }

    private void sendPacket(JSONObject packet, boolean last, Consumer<Boolean> done) throws GeneralSecurityException {
        YoruSyncCodec.PacketFile packetFile = codec.encodePacket(packet);
        File file = new File(FileLoader.getDirectory(FileLoader.MEDIA_DIR_CACHE), packetFile.name);
        try (FileOutputStream output = new FileOutputStream(file)) {
            output.write(packetFile.data);
        } catch (IOException e) {
            FileLog.e(e);
            delete(file);
            queue.postRunnable(() -> done.accept(false));
            return;
        }
        sendFile(file, "", PACKET_DELAY, last, done);
    }

    private void sendFile(File file, String caption, int delay, boolean last, Consumer<Boolean> done) {
        int current = generation;
        TLGen_InputPeer peer = inputPeer;
        Consumer<Boolean> finish = success -> {
            delete(file);
            done.accept(success);
        };
        AndroidUtilities.runOnUIThread(() -> FileLoader.getInstance(account).uploadFile(file.getAbsolutePath(), input -> queue.postRunnable(() -> {
            if (input == null || peer == null || !last && generation != current) {
                finish.accept(false);
                return;
            }
            ConnectionsManager.getInstance(account).sendRequest(fileRequest(peer, input, file.getName(), caption, delay), (response, error) -> queue.postRunnable(() -> {
                if (response instanceof TLGen_Updates updates) {
                    MessagesController.getInstance(account).processUpdates(updates, false);
                }
                finish.accept(response instanceof TLGen_Updates);
            }));
        })));
    }

    private TLMethod<?> fileRequest(TLGen_InputPeer peer, TLGen_InputFile file, String name, String caption, int delay) {
        TLRPC.TL_inputMediaUploadedDocument media = new TLRPC.TL_inputMediaUploadedDocument();
        media.file = file;
        media.force_file = true;
        media.mime_type = "application/octet-stream";
        TLRPC.TL_documentAttributeFilename attribute = new TLRPC.TL_documentAttributeFilename();
        attribute.file_name = name;
        media.attributes.add(attribute);
        TLRPC.TL_messages_sendMedia request = new TLRPC.TL_messages_sendMedia();
        request.peer = peer;
        request.message = caption;
        request.media = media;
        request.silent = true;
        request.random_id = YoruSyncKey.randomLong();
        if (!caption.isEmpty()) {
            TLRPC.TL_messageEntitySpoiler spoiler = new TLRPC.TL_messageEntitySpoiler();
            spoiler.length = caption.length();
            request.entities.add(spoiler);
            request.flags |= 8;
        }
        if (!AyuGhostConfig.isSendOnlinePackets(account)) {
            request.flags |= 1024;
            request.schedule_date = ConnectionsManager.getInstance(account).getCurrentTime() + delay;
        }
        return request;
    }

    private void upload(String mediaKey) {
        DeletedMessage saved = YoruSyncMessages.saved(account, mediaKey);
        File source = saved == null ? null : YoruSyncMessages.mediaFile(account, saved);
        if (source == null || source.length() > maxFileSize()) {
            state.uploadFailed(mediaKey, now());
            saveState();
            return;
        }
        uploading = true;
        long size = source.length();
        File encrypted = new File(FileLoader.getDirectory(FileLoader.MEDIA_DIR_CACHE), YoruSyncKey.randomId() + ".yoru");
        int current = generation;
        YoruSyncKey syncKey = key;
        Files.run(() -> {
            boolean success = YoruSyncCodec.encryptFile(source, encrypted, syncKey);
            queue.postRunnable(() -> {
                if (!success || generation != current) {
                    finishUpload(mediaKey, encrypted, current, false);
                    return;
                }
                try {
                    String caption = codec.encodeMedia(new JSONObject().put("v", 1).put("dev", state.dev).put("k", mediaKey).put("size", size));
                    sendFile(encrypted, caption, MEDIA_DELAY, false, sent -> finishUpload(mediaKey, encrypted, current, sent));
                } catch (GeneralSecurityException | JSONException e) {
                    FileLog.e(e);
                    finishUpload(mediaKey, encrypted, current, false);
                }
            });
        });
    }

    private void finishUpload(String mediaKey, File encrypted, int current, boolean success) {
        delete(encrypted);
        if (generation != current) {
            return;
        }
        uploading = false;
        if (success) {
            state.uploaded(mediaKey);
            needsPoll = true;
        } else {
            state.uploadFailed(mediaKey, now());
        }
        saveState();
        updateStatus();
        tick();
    }

    private void downloadNext() {
        if (downloading || downloads.isEmpty()) {
            return;
        }
        Download download = downloads.get(0);
        DeletedMessage saved = YoruSyncMessages.saved(account, download.key);
        if (saved == null || YoruSyncMessages.mediaFile(account, saved) != null || download.document.size > maxFileSize() + 1024 * 1024) {
            finishDownload(download, true);
            return;
        }
        downloading = true;
        int current = generation;
        YoruSyncKey syncKey = key;
        loadFile(download.document, FileLoader.PRIORITY_LOW, DOWNLOAD_TIMEOUT, file -> Files.run(() -> {
            boolean success = file != null && decrypt(download, file, syncKey);
            queue.postRunnable(() -> {
                if (generation == current) {
                    finishDownload(download, success || file != null);
                }
            });
        }));
    }

    private void loadFile(TLRPC.Document document, int priority, long timeout, Consumer<File> done) {
        String name = FileLoader.getAttachFileName(document);
        AndroidUtilities.runOnUIThread(() -> {
            NotificationCenter center = NotificationCenter.getInstance(account);
            NotificationCenter.NotificationCenterDelegate[] observer = new NotificationCenter.NotificationCenterDelegate[1];
            boolean[] finished = new boolean[1];
            Consumer<File> finish = file -> {
                if (finished[0]) {
                    return;
                }
                finished[0] = true;
                center.removeObserver(observer[0], NotificationCenter.fileLoaded);
                center.removeObserver(observer[0], NotificationCenter.fileLoadFailed);
                done.accept(file);
            };
            observer[0] = (id, currentAccount, args) -> {
                if (args.length > 0 && TextUtils.equals(String.valueOf(args[0]), name)) {
                    finish.accept(id == NotificationCenter.fileLoaded && args.length > 1 && args[1] instanceof File file ? file : id == NotificationCenter.fileLoaded ? FileLoader.getInstance(account).getPathToAttach(document, true) : null);
                }
            };
            center.addObserver(observer[0], NotificationCenter.fileLoaded);
            center.addObserver(observer[0], NotificationCenter.fileLoadFailed);
            FileLoader.getInstance(account).loadFile(document, null, priority, 1);
            AndroidUtilities.runOnUIThread(() -> finish.accept(null), timeout);
        });
    }

    private boolean decrypt(Download download, File file, YoruSyncKey syncKey) {
        File target = new File(FileLoader.getDirectory(FileLoader.MEDIA_DIR_CACHE), YoruSyncKey.randomId() + ".tmp");
        try {
            return YoruSyncCodec.decryptFile(file, target, syncKey) && YoruSyncMessages.saveFile(account, download.key, target);
        } finally {
            delete(target);
            delete(file);
        }
    }

    private void finishDownload(Download download, boolean finished) {
        downloading = false;
        downloads.remove(download);
        if (finished) {
            state.finish(List.of(download.postId));
        }
        saveState();
        updateStatus();
    }

    private void removePosts(double now) {
        ArrayList<Integer> removable = state.removablePosts(now);
        if (removable.isEmpty()) {
            return;
        }
        ArrayList<Integer> ids = new ArrayList<>(removable.subList(0, Math.min(removable.size(), 100)));
        TLMethod_channels_deleteMessages request = new TLMethod_channels_deleteMessages();
        TLGen_InputChannel_inputChannel channel = new TLGen_InputChannel_inputChannel();
        channel.channel_id = key.channelId;
        channel.access_hash = key.accessHash;
        request.channel = channel;
        request.id = ids;
        request(request, response -> {
            if (response instanceof TLGen_messages_AffectedMessages result) {
                MessagesController.getInstance(account).processNewChannelDifferenceParams(result.pts, result.pts_count, key.channelId);
                state.removed(ids);
                saveState();
            }
        });
    }

    private static final class Files {
        private static final DispatchQueue QUEUE = new DispatchQueue("yoruSyncFiles");

        static void run(Runnable runnable) {
            QUEUE.postRunnable(runnable);
        }
    }
}
