package com.khxrva.yoru.remote;

import org.json.JSONException;
import org.json.JSONObject;

import java.nio.charset.StandardCharsets;
import java.security.GeneralSecurityException;
import java.security.KeyFactory;
import java.security.MessageDigest;
import java.security.Signature;
import java.security.spec.X509EncodedKeySpec;
import java.util.Arrays;
import java.util.Base64;
import java.util.List;

import javax.crypto.Cipher;
import javax.crypto.spec.GCMParameterSpec;
import javax.crypto.spec.SecretKeySpec;

final class YoruRemoteCodec {

    static final String QUERY = "yoru1";

    private static final String ROOT = "MFkwEwYHKoZIzj0CAQYIKoZIzj0DAQcDQgAEx0N5DKPtaJ1RfsdbIW/ixRbmdagw9WntkpaywkoVks49FO6UIm65aPJumYrXetgHdRdWXHxiN+E/dj1aAXGLfg==";
    private static final int MAX_PARTS = 50;
    private static final int NONCE_SIZE = 12;

    static final class Answer {
        final String body;
        final int certificate;

        Answer(String body, int certificate) {
            this.body = body;
            this.certificate = certificate;
        }
    }

    private YoruRemoteCodec() {
    }

    static Answer open(List<String> texts, long now, int minCertificate) {
        return open(texts, ROOT, now, minCertificate);
    }

    static Answer open(List<String> texts, String root, long now, int minCertificate) {
        try {
            byte[] plain = unseal(join(texts));
            if (plain.length < 3 || plain[0] != 'Y' || plain[1] != 'R' || plain[2] != '1') {
                return null;
            }
            byte[][] fields = new byte[3][];
            int offset = 3;
            for (int i = 0; i < fields.length; i++) {
                int size = (plain[offset] & 0xFF) << 8 | plain[offset + 1] & 0xFF;
                offset += 2;
                if (size > plain.length - offset) {
                    return null;
                }
                fields[i] = Arrays.copyOfRange(plain, offset, offset + size);
                offset += size;
            }
            byte[] body = Arrays.copyOfRange(plain, offset, plain.length);
            if (!verify(root, "yoru cert 1\n", fields[0], fields[1])) {
                return null;
            }
            JSONObject certificate = new JSONObject(new String(fields[0], StandardCharsets.UTF_8));
            int number = certificate.getInt("n");
            if (certificate.getLong("u") <= now || number < minCertificate || !verify(certificate.getString("k"), "yoru body 1\n", body, fields[2])) {
                return null;
            }
            return new Answer(new String(body, StandardCharsets.UTF_8), number);
        } catch (GeneralSecurityException | JSONException | IllegalArgumentException | IndexOutOfBoundsException e) {
            return null;
        }
    }

    private static String join(List<String> texts) {
        String[] parts = null;
        for (String text : texts) {
            int slash = text.indexOf('/');
            int colon = text.indexOf(':');
            if (slash < 0 || colon < slash) {
                throw new IllegalArgumentException();
            }
            int index = Integer.parseInt(text.substring(0, slash));
            int total = Integer.parseInt(text.substring(slash + 1, colon));
            if (index < 1 || index > total || total > MAX_PARTS || parts != null && parts.length != total) {
                throw new IllegalArgumentException();
            }
            if (parts == null) {
                parts = new String[total];
            }
            parts[index - 1] = text.substring(colon + 1);
        }
        if (parts == null || Arrays.asList(parts).contains(null)) {
            throw new IllegalArgumentException();
        }
        return String.join("", parts);
    }

    private static byte[] unseal(String text) throws GeneralSecurityException {
        byte[] data = Base64.getDecoder().decode(text);
        byte[] seal = MessageDigest.getInstance("SHA-256").digest("yoru remote settings 1".getBytes(StandardCharsets.UTF_8));
        Cipher cipher = Cipher.getInstance("AES/GCM/NoPadding");
        cipher.init(Cipher.DECRYPT_MODE, new SecretKeySpec(seal, "AES"), new GCMParameterSpec(128, data, 0, NONCE_SIZE));
        return cipher.doFinal(data, NONCE_SIZE, data.length - NONCE_SIZE);
    }

    private static boolean verify(String key, String prefix, byte[] data, byte[] sign) throws GeneralSecurityException {
        Signature signature = Signature.getInstance("SHA256withECDSA");
        signature.initVerify(KeyFactory.getInstance("EC").generatePublic(new X509EncodedKeySpec(Base64.getDecoder().decode(key))));
        signature.update(prefix.getBytes(StandardCharsets.UTF_8));
        signature.update(data);
        return signature.verify(sign);
    }
}
