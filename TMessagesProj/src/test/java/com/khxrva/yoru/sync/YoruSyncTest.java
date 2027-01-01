package com.khxrva.yoru.sync;

import static org.junit.Assert.assertArrayEquals;
import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertTrue;

import org.json.JSONArray;
import org.json.JSONObject;
import org.junit.Test;

import java.io.File;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Base64;
import java.util.HashSet;
import java.util.List;
import java.util.TreeMap;

import javax.crypto.Cipher;
import javax.crypto.spec.GCMParameterSpec;

public class YoruSyncTest {

    private static final String KEY = "yoru-sync:1:777:1234567890:-5:AAECAwQFBgcICQoLDA0ODxAREhMUFRYXGBkaGxwdHh8";
    private static final String PACKET = "YORU1:AAAAAAAAAAAA:1:1:AAECAwQFBgcICQoLNoIy8qIBuTAcWF3xziHQvrZF4MyH1_2T9h_yR9wMiO_xJZEx0x80ZHSozR8xK2ejcYFuF07mSF_DnxFe4bkJXSmR-Clbua0m50VBoavMSQLfxuiAVUCIM1dTVyllF5LtHJHO6uIls8zJym4mtiqEOBaZUg6JtDHTr6yOJ1G_SUozN5Vmh0WKrV7dZV788IoYBq_CgPjapk-nkccNv9dHMUfNbiOhKccR_BD0u5l-DehnzCLJqSa1rtRo0lSgscTon7EO2hblA6izTYqYtpMYrcvyIzRA5E6oZtxBJvIFDMhv9Svf";
    private static final String PACKET_FILE = "WU9SVVBLVDFBQUFBQUFBQUFBQUEAAQIDBAUGBwgJCgs2gjLyogG5MBxYXfHOIdC+tkXgzIfX/ZP2H/JH3AyI7/ElkTHTHzRkdKjNHzErZ6NxgW4XTuZIX8OfEV7huQldKZH4KVu5rSbnRUGhq8xJAt/G6IBVQIgzV1NXKWUXku0ckc7q4iWzzMnKbia2KoQ4FplSDom0MdOvrI4nUb9JSjM3lWaHRYqtXt1lXvzwihgGr8KA+NqmT6eRxw2/10cxR81uI6EpxxH8EPS7mX4N6GfMIsmpJrWu1GjSVKCxxOifsQ7aFuUDqLNNipi2kxity/IjNEDkTqhm3EEm8gUMyG/1K98=";
    private static final String MEDIA = "YORU1M:AAAAAAAAAAAA:AAECAwQFBgcICQoLNoI14qYBuSdUH0_Vmi_I9_AatPiRyeXBohHqb85UjqWqYIMn0xwibGf5-vxzBzJ8Iz_ymQZ1yWXOLA";
    private static final String SMALL_FILE = "594f52554d4544310909090909090909090909090909090909090909090909090909090909090909ee89075a70ea77289616b74977fca61d2fcebd878810d1245f47";
    private static final String EMPTY_FILE = "594f52554d4544310909090909090909090909090909090909090909090909090909090909090909b6295b7332ea22126252f8b67ae340ac";

    private static final class Channel {
        final TreeMap<Integer, String> posts = new TreeMap<>();
        int nextId = 1;

        void post(String text) {
            posts.put(nextId++, text);
        }

        void post(YoruSyncCodec.PacketFile file) {
            post("file:" + Base64.getEncoder().encodeToString(file.data));
        }
    }

    private static final class Client {
        final YoruSyncCodec codec;
        YoruSyncState state;
        final ArrayList<JSONObject> applied = new ArrayList<>();
        final HashSet<String> files = new HashSet<>();
        int uploadCount;

        Client(String dev) throws Exception {
            codec = new YoruSyncCodec(YoruSyncKey.parse(KEY));
            state = new YoruSyncState(dev);
        }

        void step(Channel channel, double now) throws Exception {
            state.expire(now);
            ArrayList<String[]> needs = new ArrayList<>();
            for (int id : new ArrayList<>(channel.posts.keySet())) {
                if (id <= state.cursor() || state.isProcessed(id)) {
                    continue;
                }
                String text = channel.posts.get(id);
                YoruSyncCodec.Post post = text.startsWith("file:") ? codec.decodeFile(Base64.getDecoder().decode(text.substring(5)), id) : codec.decode(text, id);
                switch (post.kind) {
                    case PACKET:
                        for (JSONObject event : state.receive(post.value, post.postIds, now)) {
                            applied.add(event);
                            JSONObject media = event.optJSONObject("media");
                            String key = YoruSyncState.messageKey(event);
                            if (media != null && media.optBoolean("has") && !files.contains(key)) {
                                needs.add(new String[]{key, post.value.getString("dev")});
                            }
                        }
                        state.finish(post.postIds);
                        break;
                    case MEDIA:
                        if (state.receiveMedia(post.value, id, (int) now, now)) {
                            files.add(post.value.getString("k"));
                            state.finish(List.of(id));
                        }
                        break;
                    case FOREIGN:
                        state.passed(id);
                        break;
                    default:
                        state.waiting(id, (int) now);
                }
            }
            for (String[] need : needs) {
                state.request(need[0], need[1], now);
            }
            JSONObject packet = state.nextPacket(state.dev, "test", now);
            if (packet != null) {
                channel.post(codec.encodePacket(packet));
                state.sent(packet, now);
            }
            String upload = state.nextUpload(now);
            if (upload != null && files.contains(upload)) {
                channel.post(codec.encodeMedia(new JSONObject().put("v", 1).put("dev", state.dev).put("k", upload).put("size", 1)));
                uploadCount++;
                state.uploaded(upload);
            }
            ArrayList<Integer> removable = state.removablePosts(now);
            for (int id : removable) {
                channel.posts.remove(id);
            }
            state.removed(removable);
            state = YoruSyncState.parse(state.serialize());
        }
    }

    private static JSONObject deleted(int id, boolean media) throws Exception {
        JSONObject event = new JSONObject().put("t", "del").put("chat", "u42").put("id", id).put("text", "text");
        if (media) {
            event.put("media", new JSONObject().put("kind", "photo").put("size", 1).put("has", true));
        }
        return event;
    }

    private static double run(List<Client> clients, Channel channel, double start, int seconds) throws Exception {
        for (int second = 0; second < seconds; second++) {
            for (Client client : clients) {
                client.step(channel, start + second);
            }
        }
        return start + seconds;
    }

    private static double hello(List<Client> clients, Channel channel, double now) throws Exception {
        for (Client client : clients) {
            JSONObject packet = new JSONObject().put("v", 1).put("dev", client.state.dev).put("name", client.state.dev).put("os", "test").put("time", (int) now).put("cur", 0).put("ev", new JSONArray());
            for (String text : oldParts(client.codec.encodePacket(packet))) {
                channel.post(text);
            }
        }
        return run(clients, channel, now, 3);
    }

    private static ArrayList<String> oldParts(YoruSyncCodec.PacketFile file) {
        String id = new String(file.data, 8, 12, StandardCharsets.US_ASCII);
        byte[] data = Arrays.copyOfRange(file.data, 20, file.data.length);
        int count = (data.length + 2899) / 2900;
        ArrayList<String> result = new ArrayList<>();
        for (int i = 0; i < count; i++) {
            result.add("YORU1:" + id + ":" + (i + 1) + ":" + count + ":" + YoruSyncKey.toBase64(Arrays.copyOfRange(data, i * 2900, Math.min((i + 1) * 2900, data.length))));
        }
        return result;
    }

    private static String hex(byte[] data) {
        StringBuilder result = new StringBuilder();
        for (byte value : data) {
            result.append(String.format("%02x", value));
        }
        return result.toString();
    }

    @Test
    public void vectors() throws Exception {
        YoruSyncKey key = YoruSyncKey.parse(KEY);
        assertEquals(KEY, key.text());
        assertNull(YoruSyncKey.parse("yoru-sync:1:777:5:6:AAEC"));
        YoruSyncCodec codec = new YoruSyncCodec(key);
        YoruSyncCodec.Post packet = codec.decode(PACKET, 9);
        assertEquals(YoruSyncCodec.Kind.PACKET, packet.kind);
        assertEquals(List.of(9), packet.postIds);
        assertEquals("\u043f\u0440\u0438\u0432\u0435\u0442 https://x.y/z", packet.value.getJSONArray("ev").getJSONObject(0).getString("text"));
        byte[] file = Base64.getDecoder().decode(PACKET_FILE);
        YoruSyncCodec.Post same = codec.decodeFile(file, 9);
        assertEquals(YoruSyncCodec.Kind.PACKET, same.kind);
        assertEquals(List.of(9), same.postIds);
        assertEquals(packet.value.toString(), same.value.toString());
        byte[] nonce = Arrays.copyOfRange(file, 20, 32);
        Cipher cipher = Cipher.getInstance("AES/GCM/NoPadding");
        cipher.init(Cipher.DECRYPT_MODE, key.packetKey(), new GCMParameterSpec(128, nonce));
        cipher.updateAAD("YORU1:AAAAAAAAAAAA:777".getBytes(StandardCharsets.UTF_8));
        String plain = new String(cipher.doFinal(file, 32, file.length - 32), StandardCharsets.UTF_8);
        YoruSyncCodec.PacketFile encoded = codec.encodePacket(plain, "AAAAAAAAAAAA", nonce);
        assertEquals("AAAAAAAAAAAA.yorusync", encoded.name);
        assertEquals(PACKET_FILE, Base64.getEncoder().encodeToString(encoded.data));
        assertEquals(YoruSyncCodec.Kind.UNREADABLE, codec.decodeFile("YORUPKT1AAAAAAAAAAAAbroken".getBytes(StandardCharsets.US_ASCII), 9).kind);
        assertEquals(YoruSyncCodec.Kind.FOREIGN, codec.decodeFile("something else, not a packet".getBytes(StandardCharsets.US_ASCII), 9).kind);
        assertEquals(YoruSyncCodec.Kind.FOREIGN, codec.decodeFile(new byte[0], 9).kind);
        assertTrue(YoruSyncCodec.isPacketFile("AAAAAAAAAAAA.yorusync", 300));
        assertFalse(YoruSyncCodec.isPacketFile("AAAAAAAAAAAA.yoru", 300));
        assertFalse(YoruSyncCodec.isPacketFile(null, 300));
        assertFalse(YoruSyncCodec.isPacketFile("a.yorusync", 5_000_000));
        YoruSyncCodec.Post media = codec.decode(MEDIA, 1);
        assertEquals(YoruSyncCodec.Kind.MEDIA, media.kind);
        assertEquals("devA", media.value.getString("dev"));
        assertEquals("u42:7", media.value.getString("k"));
        assertEquals(10, media.value.getInt("size"));
        YoruSyncCodec other = new YoruSyncCodec(YoruSyncKey.parse(KEY.replace(":777:", ":778:")));
        assertEquals(YoruSyncCodec.Kind.UNREADABLE, other.decode(PACKET, 1).kind);
        assertEquals(YoruSyncCodec.Kind.UNREADABLE, other.decodeFile(file, 1).kind);
        assertEquals(YoruSyncCodec.Kind.FOREIGN, codec.decode("hello", 1).kind);
        assertEquals(YoruSyncCodec.Kind.UNREADABLE, codec.decode("YORU1:a:1:0:AA", 1).kind);
    }

    @Test
    public void mediaCipher() throws Exception {
        YoruSyncKey key = YoruSyncKey.parse(KEY);
        byte[] salt = new byte[32];
        Arrays.fill(salt, (byte) 9);
        for (int size : new int[]{10, 0, 1 << 20, (2 << 20) + 5}) {
            byte[] data = new byte[size];
            for (int i = 0; i < size; i++) {
                data[i] = (byte) (i * 7 + i / 251);
            }
            if (size == 10) {
                data = "0123456789".getBytes(StandardCharsets.US_ASCII);
            }
            File source = File.createTempFile("yoru", "a");
            File encrypted = File.createTempFile("yoru", "b");
            File decrypted = File.createTempFile("yoru", "c");
            Files.write(source.toPath(), data);
            assertTrue(YoruSyncCodec.encryptFile(source, encrypted, key, salt));
            assertTrue(YoruSyncCodec.decryptFile(encrypted, decrypted, key));
            assertArrayEquals(data, Files.readAllBytes(decrypted.toPath()));
            byte[] bytes = Files.readAllBytes(encrypted.toPath());
            if (size <= 10) {
                assertEquals(size == 10 ? SMALL_FILE : EMPTY_FILE, hex(bytes));
            }
            Files.write(encrypted.toPath(), Arrays.copyOf(bytes, bytes.length - (size > (2 << 20) ? 21 : 1)));
            assertFalse(YoruSyncCodec.decryptFile(encrypted, decrypted, key));
            assertTrue(source.delete() && encrypted.delete() && decrypted.delete());
        }
    }

    @Test
    public void longPacket() throws Exception {
        YoruSyncCodec codec = new YoruSyncCodec(YoruSyncKey.parse(KEY));
        String text = "\u0436".repeat(9000);
        YoruSyncCodec.PacketFile file = codec.encodePacket(new JSONObject().put("v", 1).put("dev", "a").put("ev", new JSONArray().put(deleted(1, false).put("text", text))));
        assertEquals(text, codec.decodeFile(file.data, 1).value.getJSONArray("ev").getJSONObject(0).getString("text"));
        ArrayList<String> parts = oldParts(file);
        assertTrue(parts.size() > 5);
        for (int i = parts.size() - 1; i >= 0; i--) {
            assertTrue(parts.get(i).length() <= 4096);
            YoruSyncCodec.Post post = codec.decode(parts.get(i), i + 1);
            assertEquals(i == 0 ? YoruSyncCodec.Kind.PACKET : YoruSyncCodec.Kind.PARTIAL, post.kind);
            if (i == 0) {
                assertEquals(text, post.value.getJSONArray("ev").getJSONObject(0).getString("text"));
            }
        }
    }

    @Test
    public void bothSawTheDeletion() throws Exception {
        Channel channel = new Channel();
        List<Client> clients = List.of(new Client("a"), new Client("b"));
        double now = hello(clients, channel, 1000);
        for (Client client : clients) {
            client.files.add("u42:1");
            client.state.enqueue(deleted(1, true), now);
        }
        run(clients, channel, now, 90);
        assertEquals(0, clients.get(0).applied.size());
        assertEquals(1, clients.get(1).applied.size());
        assertEquals(0, clients.get(0).uploadCount + clients.get(1).uploadCount);
        assertTrue(channel.posts.size() <= 2);
        assertEquals("[b]", clients.get(0).state.devices.keySet().toString());
    }

    @Test
    public void missingMediaIsRequested() throws Exception {
        Channel channel = new Channel();
        List<Client> clients = List.of(new Client("a"), new Client("b"));
        double now = hello(clients, channel, 1000);
        clients.get(1).files.add("u42:1");
        clients.get(1).state.enqueue(deleted(1, true), now);
        run(clients, channel, now, 90);
        assertEquals(1, clients.get(0).applied.size());
        assertTrue(clients.get(0).files.contains("u42:1"));
        assertEquals(1, clients.get(1).uploadCount);
        assertTrue(channel.posts.size() <= 2);
    }

    @Test
    public void offlineDevice() throws Exception {
        Channel channel = new Channel();
        List<Client> clients = List.of(new Client("a"), new Client("b"));
        double now = hello(clients, channel, 1000);
        for (int id = 1; id <= 60; id++) {
            clients.get(0).files.add("u42:" + id);
            clients.get(0).state.enqueue(deleted(id, id % 20 == 0), now);
        }
        now = run(clients.subList(0, 1), channel, now, 90);
        assertEquals(3, clients.get(0).uploadCount);
        now = run(clients.subList(1, 2), channel, now + 5000, 30);
        assertEquals(60, clients.get(1).applied.size());
        assertEquals(3, clients.get(1).files.size());
        run(clients, channel, now, 60);
        assertTrue(channel.posts.size() <= 2);
        assertEquals(3, clients.get(0).uploadCount);
        assertEquals(0, clients.get(0).applied.size());
    }

    @Test
    public void threeDevices() throws Exception {
        Channel channel = new Channel();
        List<Client> clients = List.of(new Client("a"), new Client("b"), new Client("c"));
        double now = hello(clients, channel, 1000);
        clients.get(1).files.add("u42:1");
        clients.get(1).state.enqueue(deleted(1, true), now);
        now = run(clients.subList(0, 2), channel, now, 120);
        assertEquals(1, clients.get(0).applied.size());
        assertTrue(channel.posts.size() > 3);
        run(clients, channel, now, 120);
        assertEquals(1, clients.get(2).applied.size());
        assertTrue(clients.get(2).files.contains("u42:1"));
        assertTrue(channel.posts.size() <= 4);
        assertEquals(1, clients.get(1).uploadCount);
    }

    @Test
    public void foreignAndBrokenPosts() throws Exception {
        Channel channel = new Channel();
        List<Client> clients = List.of(new Client("a"), new Client("b"));
        channel.post("my note");
        channel.post("YORU1:zzzz:1:1:AAAA");
        double now = hello(clients, channel, 1000);
        clients.get(0).state.enqueue(deleted(1, false), now);
        now = run(clients, channel, now, 60);
        assertEquals(1, clients.get(1).applied.size());
        now = run(clients, channel, now + 3 * 86400, 10);
        clients.get(0).state.enqueue(deleted(2, false), now);
        run(clients, channel, now, 60);
        assertEquals(3, channel.posts.values().stream().filter(text -> text.startsWith("YORU1:") || text.startsWith("file:")).count());
        assertTrue(channel.posts.containsValue("my note"));
    }

    @Test
    public void leaving() throws Exception {
        Channel channel = new Channel();
        List<Client> clients = List.of(new Client("a"), new Client("b"));
        double now = hello(clients, channel, 1000);
        channel.post(clients.get(1).codec.encodePacket(clients.get(1).state.byePacket("b", "test", now)));
        run(clients.subList(0, 1), channel, now, 3);
        assertTrue(clients.get(0).state.devices.isEmpty());
    }
}
