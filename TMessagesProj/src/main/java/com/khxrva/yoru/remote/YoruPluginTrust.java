package com.khxrva.yoru.remote;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.text.Normalizer;
import java.util.Locale;

public enum YoruPluginTrust {
    UNKNOWN,
    VERIFIED,
    IMPOSTOR,
    BLOCKED;

    private static final String SIMILAR = "\u0430\u0435\u043E\u0440\u0441\u0443\u0445\u0455\u0456\u0501\u051D\u04BB\u04330";
    private static final String LATIN = "aeopcyxsidwhro";

    public static String hash(File file) throws IOException {
        MessageDigest digest;
        try {
            digest = MessageDigest.getInstance("SHA-256");
        } catch (NoSuchAlgorithmException e) {
            throw new IOException(e);
        }
        try (InputStream input = new FileInputStream(file)) {
            byte[] buffer = new byte[8192];
            int read;
            while ((read = input.read(buffer)) != -1) {
                digest.update(buffer, 0, read);
            }
        }
        StringBuilder result = new StringBuilder();
        for (byte value : digest.digest()) {
            result.append(Character.forDigit(value >> 4 & 15, 16)).append(Character.forDigit(value & 15, 16));
        }
        return result.toString();
    }

    static boolean claimsYoru(String author) {
        if (author == null) {
            return false;
        }
        StringBuilder result = new StringBuilder();
        Normalizer.normalize(author, Normalizer.Form.NFKC).toLowerCase(Locale.ROOT).codePoints().forEach(symbol -> {
            int index = SIMILAR.indexOf(symbol);
            if (index >= 0) {
                result.append(LATIN.charAt(index));
            } else if (Character.isLetterOrDigit(symbol)) {
                result.appendCodePoint(symbol);
            }
        });
        String plain = result.toString();
        return plain.equals("yoru") || plain.contains("yorugram") || plain.contains("yoruhelp") || plain.contains("shxdw");
    }
}
