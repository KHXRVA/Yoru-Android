package com.khxrva.yoru.sync;

import java.nio.charset.StandardCharsets;
import java.security.GeneralSecurityException;
import java.security.SecureRandom;
import java.util.Arrays;
import java.util.Base64;

import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;

public final class YoruSyncKey {

    private static final String PREFIX = "yoru-sync";
    private static final SecureRandom RANDOM = new SecureRandom();

    public final long accountId;
    public final long channelId;
    public final long accessHash;
    private final byte[] secret;

    private YoruSyncKey(long accountId, long channelId, long accessHash, byte[] secret) {
        this.accountId = accountId;
        this.channelId = channelId;
        this.accessHash = accessHash;
        this.secret = secret;
    }

    public static YoruSyncKey create(long accountId, long channelId, long accessHash) {
        return new YoruSyncKey(accountId, channelId, accessHash, randomBytes(32));
    }

    public static YoruSyncKey parse(String text) {
        if (text == null) {
            return null;
        }
        String[] parts = text.trim().split(":", -1);
        if (parts.length != 6 || !PREFIX.equals(parts[0]) || !"1".equals(parts[1])) {
            return null;
        }
        try {
            byte[] secret = fromBase64(parts[5]);
            if (secret == null || secret.length != 32) {
                return null;
            }
            return new YoruSyncKey(Long.parseLong(parts[2]), Long.parseLong(parts[3]), Long.parseLong(parts[4]), secret);
        } catch (NumberFormatException e) {
            return null;
        }
    }

    public String text() {
        return PREFIX + ":1:" + accountId + ":" + channelId + ":" + accessHash + ":" + toBase64(secret);
    }

    SecretKeySpec packetKey() throws GeneralSecurityException {
        return derive(new byte[32], "yoru sync packet");
    }

    SecretKeySpec mediaKey(byte[] salt) throws GeneralSecurityException {
        return derive(salt, "yoru sync media");
    }

    private SecretKeySpec derive(byte[] salt, String info) throws GeneralSecurityException {
        byte[] pseudoRandomKey = hmac(salt, secret);
        byte[] label = info.getBytes(StandardCharsets.UTF_8);
        byte[] input = Arrays.copyOf(label, label.length + 1);
        input[label.length] = 1;
        return new SecretKeySpec(hmac(pseudoRandomKey, input), "AES");
    }

    private static byte[] hmac(byte[] key, byte[] data) throws GeneralSecurityException {
        Mac mac = Mac.getInstance("HmacSHA256");
        mac.init(new SecretKeySpec(key, "HmacSHA256"));
        return mac.doFinal(data);
    }

    static byte[] randomBytes(int count) {
        byte[] result = new byte[count];
        RANDOM.nextBytes(result);
        return result;
    }

    static long randomLong() {
        return RANDOM.nextLong();
    }

    static String randomId() {
        return toBase64(randomBytes(9));
    }

    static String toBase64(byte[] data) {
        return Base64.getUrlEncoder().withoutPadding().encodeToString(data);
    }

    static byte[] fromBase64(String text) {
        try {
            return Base64.getUrlDecoder().decode(text);
        } catch (IllegalArgumentException e) {
            return null;
        }
    }
}
