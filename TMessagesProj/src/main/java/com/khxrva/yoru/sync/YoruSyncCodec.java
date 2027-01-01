package com.khxrva.yoru.sync;

import org.json.JSONException;
import org.json.JSONObject;

import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.EOFException;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.nio.charset.StandardCharsets;
import java.security.GeneralSecurityException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;

import javax.crypto.Cipher;
import javax.crypto.spec.GCMParameterSpec;
import javax.crypto.spec.SecretKeySpec;

public final class YoruSyncCodec {

    private static final String PACKET_PREFIX = "YORU1";
    private static final String MEDIA_PREFIX = "YORU1M";
    private static final byte[] PACKET_MAGIC = "YORUPKT1".getBytes(StandardCharsets.US_ASCII);
    private static final String PACKET_SUFFIX = ".yorusync";
    private static final int PACKET_ID_SIZE = 12;
    public static final int MAX_PACKET_SIZE = 4 * 1024 * 1024;
    private static final int NONCE_SIZE = 12;
    private static final int TAG_SIZE = 16;
    private static final byte[] MAGIC = "YORUMED1".getBytes(StandardCharsets.US_ASCII);
    private static final int SALT_SIZE = 32;
    private static final int CHUNK_SIZE = 1024 * 1024;

    public enum Kind {
        PACKET,
        MEDIA,
        PARTIAL,
        UNREADABLE,
        FOREIGN
    }

    public static final class Post {
        public final Kind kind;
        public final JSONObject value;
        public final ArrayList<Integer> postIds;

        private Post(Kind kind, JSONObject value, ArrayList<Integer> postIds) {
            this.kind = kind;
            this.value = value;
            this.postIds = postIds;
        }
    }

    public static final class PacketFile {
        public final String name;
        public final byte[] data;

        private PacketFile(String name, byte[] data) {
            this.name = name;
            this.data = data;
        }
    }

    private static final class Parts {
        final HashMap<Integer, byte[]> values = new HashMap<>();
        final ArrayList<Integer> postIds = new ArrayList<>();
    }

    private final YoruSyncKey key;
    private final SecretKeySpec packetKey;
    private final HashMap<String, Parts> parts = new HashMap<>();

    public YoruSyncCodec(YoruSyncKey key) throws GeneralSecurityException {
        this.key = key;
        this.packetKey = key.packetKey();
    }

    private static Cipher cipher(int mode, SecretKeySpec key, byte[] nonce) throws GeneralSecurityException {
        Cipher cipher = Cipher.getInstance("AES/GCM/NoPadding");
        cipher.init(mode, key, new GCMParameterSpec(TAG_SIZE * 8, nonce));
        return cipher;
    }

    private byte[] associatedData(String prefix, String id) {
        return (prefix + ":" + id + ":" + key.accountId).getBytes(StandardCharsets.UTF_8);
    }

    private byte[] seal(JSONObject value, String prefix, String id) throws GeneralSecurityException {
        return seal(value.toString(), prefix, id, YoruSyncKey.randomBytes(NONCE_SIZE));
    }

    private byte[] seal(String value, String prefix, String id, byte[] nonce) throws GeneralSecurityException {
        Cipher cipher = cipher(Cipher.ENCRYPT_MODE, packetKey, nonce);
        cipher.updateAAD(associatedData(prefix, id));
        byte[] encrypted = cipher.doFinal(value.getBytes(StandardCharsets.UTF_8));
        byte[] result = Arrays.copyOf(nonce, NONCE_SIZE + encrypted.length);
        System.arraycopy(encrypted, 0, result, NONCE_SIZE, encrypted.length);
        return result;
    }

    private JSONObject open(byte[] data, String prefix, String id) {
        if (data == null || data.length < NONCE_SIZE + TAG_SIZE) {
            return null;
        }
        try {
            Cipher cipher = cipher(Cipher.DECRYPT_MODE, packetKey, Arrays.copyOf(data, NONCE_SIZE));
            cipher.updateAAD(associatedData(prefix, id));
            byte[] plain = cipher.doFinal(data, NONCE_SIZE, data.length - NONCE_SIZE);
            JSONObject result = new JSONObject(new String(plain, StandardCharsets.UTF_8));
            return result.optInt("v") == 1 ? result : null;
        } catch (GeneralSecurityException | JSONException e) {
            return null;
        }
    }

    public PacketFile encodePacket(JSONObject packet) throws GeneralSecurityException {
        return encodePacket(packet.toString(), YoruSyncKey.randomId(), YoruSyncKey.randomBytes(NONCE_SIZE));
    }

    PacketFile encodePacket(String packet, String id, byte[] nonce) throws GeneralSecurityException {
        ByteArrayOutputStream result = new ByteArrayOutputStream();
        for (byte[] piece : new byte[][]{PACKET_MAGIC, id.getBytes(StandardCharsets.US_ASCII), seal(packet, PACKET_PREFIX, id, nonce)}) {
            result.write(piece, 0, piece.length);
        }
        return new PacketFile(id + PACKET_SUFFIX, result.toByteArray());
    }

    public static boolean isPacketFile(String name, long size) {
        return name != null && name.endsWith(PACKET_SUFFIX) && size <= MAX_PACKET_SIZE;
    }

    public Post decodeFile(byte[] data, int postId) {
        int headerSize = PACKET_MAGIC.length + PACKET_ID_SIZE;
        if (data.length <= headerSize || !Arrays.equals(Arrays.copyOf(data, PACKET_MAGIC.length), PACKET_MAGIC)) {
            return new Post(Kind.FOREIGN, null, null);
        }
        String id = new String(data, PACKET_MAGIC.length, PACKET_ID_SIZE, StandardCharsets.UTF_8);
        JSONObject packet = open(Arrays.copyOfRange(data, headerSize, data.length), PACKET_PREFIX, id);
        if (packet == null) {
            return new Post(Kind.UNREADABLE, null, null);
        }
        ArrayList<Integer> postIds = new ArrayList<>();
        postIds.add(postId);
        return new Post(Kind.PACKET, packet, postIds);
    }

    public String encodeMedia(JSONObject header) throws GeneralSecurityException {
        String id = YoruSyncKey.randomId();
        return MEDIA_PREFIX + ":" + id + ":" + YoruSyncKey.toBase64(seal(header, MEDIA_PREFIX, id));
    }

    public Post decode(String text, int postId) {
        String[] fields = (text == null ? "" : text.trim()).split(":", -1);
        if (fields.length == 3 && MEDIA_PREFIX.equals(fields[0])) {
            JSONObject header = open(YoruSyncKey.fromBase64(fields[2]), MEDIA_PREFIX, fields[1]);
            return new Post(header == null ? Kind.UNREADABLE : Kind.MEDIA, header, null);
        }
        if (fields.length != 5 || !PACKET_PREFIX.equals(fields[0])) {
            return new Post(Kind.FOREIGN, null, null);
        }
        int index;
        int count;
        try {
            index = Integer.parseInt(fields[2]);
            count = Integer.parseInt(fields[3]);
        } catch (NumberFormatException e) {
            return new Post(Kind.UNREADABLE, null, null);
        }
        byte[] data = YoruSyncKey.fromBase64(fields[4]);
        if (data == null || count < 1 || count > 1000 || index < 1 || index > count) {
            return new Post(Kind.UNREADABLE, null, null);
        }
        String id = fields[1];
        Parts current = parts.computeIfAbsent(id, ignored -> new Parts());
        current.values.put(index, data);
        if (!current.postIds.contains(postId)) {
            current.postIds.add(postId);
        }
        if (current.values.size() < count) {
            return new Post(Kind.PARTIAL, null, null);
        }
        parts.remove(id);
        ByteArrayOutputStream combined = new ByteArrayOutputStream();
        for (int i = 1; i <= count; i++) {
            byte[] value = current.values.get(i);
            if (value == null) {
                return new Post(Kind.UNREADABLE, null, null);
            }
            combined.write(value, 0, value.length);
        }
        JSONObject packet = open(combined.toByteArray(), PACKET_PREFIX, id);
        if (packet == null) {
            return new Post(Kind.UNREADABLE, null, null);
        }
        Collections.sort(current.postIds);
        return new Post(Kind.PACKET, packet, current.postIds);
    }

    private static byte[] mediaNonce(long index, boolean isLast) {
        byte[] result = new byte[NONCE_SIZE];
        for (int i = 0; i < 8; i++) {
            result[3 + i] = (byte) (index >>> (56 - 8 * i));
        }
        result[11] = (byte) (isLast ? 1 : 0);
        return result;
    }

    public static boolean encryptFile(File source, File target, YoruSyncKey key) {
        return encryptFile(source, target, key, YoruSyncKey.randomBytes(SALT_SIZE));
    }

    static boolean encryptFile(File source, File target, YoruSyncKey key, byte[] salt) {
        try (DataInputStream input = new DataInputStream(new FileInputStream(source)); OutputStream output = new FileOutputStream(target)) {
            SecretKeySpec mediaKey = key.mediaKey(salt);
            output.write(MAGIC);
            output.write(salt);
            long remaining = source.length();
            byte[] buffer = new byte[(int) Math.min(remaining, CHUNK_SIZE)];
            for (long index = 0; ; index++) {
                int count = (int) Math.min(remaining, CHUNK_SIZE);
                boolean isLast = remaining <= CHUNK_SIZE;
                input.readFully(buffer, 0, count);
                output.write(cipher(Cipher.ENCRYPT_MODE, mediaKey, mediaNonce(index, isLast)).doFinal(buffer, 0, count));
                remaining -= count;
                if (isLast) {
                    return true;
                }
            }
        } catch (IOException | GeneralSecurityException e) {
            return false;
        }
    }

    public static boolean decryptFile(File source, File target, YoruSyncKey key) {
        try (DataInputStream input = new DataInputStream(new FileInputStream(source)); OutputStream output = new FileOutputStream(target)) {
            byte[] magic = new byte[MAGIC.length];
            byte[] salt = new byte[SALT_SIZE];
            input.readFully(magic);
            input.readFully(salt);
            if (!Arrays.equals(magic, MAGIC)) {
                return false;
            }
            SecretKeySpec mediaKey = key.mediaKey(salt);
            long remaining = source.length() - MAGIC.length - SALT_SIZE;
            byte[] buffer = new byte[(int) Math.min(Math.max(remaining, 0), CHUNK_SIZE + TAG_SIZE)];
            for (long index = 0; ; index++) {
                int count = (int) Math.min(remaining, CHUNK_SIZE + TAG_SIZE);
                boolean isLast = remaining <= CHUNK_SIZE + TAG_SIZE;
                if (count < TAG_SIZE) {
                    throw new EOFException();
                }
                input.readFully(buffer, 0, count);
                output.write(cipher(Cipher.DECRYPT_MODE, mediaKey, mediaNonce(index, isLast)).doFinal(buffer, 0, count));
                remaining -= count;
                if (isLast) {
                    return true;
                }
            }
        } catch (IOException | GeneralSecurityException e) {
            return false;
        }
    }
}
