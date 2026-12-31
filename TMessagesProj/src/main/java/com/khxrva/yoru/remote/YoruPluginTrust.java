package com.khxrva.yoru.remote;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.text.Normalizer;

public enum YoruPluginTrust {
    UNKNOWN,
    VERIFIED,
    IMPOSTOR,
    BLOCKED;

    private static final String SIMILAR = "0\u0430\u0433\u0435\u043E\u0440\u0441\u0443\u0445\u0455\u0456\u04AF\u04BB\u0501\u051D\u03B1\u03BF\u03C5\u03B3";
    private static final String LATIN = "oareopcyxsiyhdwaouy";
    private static final int GREEK_CAPITAL_UPSILON = 0x03A5;

    private static final String NAME = "yoru";
    private static final String[] INSIDE = {"yorugram", "yoruhelp", "shxdw"};
    private static final String[] ENDINGS = {"android", "app", "bot", "channel", "chat", "client", "desktop", "dev", "ios", "news", "official", "plugin", "support", "team"};
    private static final String RUSSIAN_NAME = "\u0439\u043E\u0440\u0443";
    private static final String[] RUSSIAN_INSIDE = {"\u0439\u043E\u0440\u0443\u0433\u0440\u0430\u043C"};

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

    static boolean claimsYoru(String text) {
        return text != null && (claims(plain(text, true), NAME, INSIDE, ENDINGS) || claims(plain(text, false), RUSSIAN_NAME, RUSSIAN_INSIDE, new String[0]));
    }

    private static String plain(String text, boolean latin) {
        StringBuilder result = new StringBuilder();
        Normalizer.normalize(text, latin ? Normalizer.Form.NFKD : Normalizer.Form.NFKC).codePoints().forEach(original -> {
            int symbol = latin && original == GREEK_CAPITAL_UPSILON ? 'y' : Character.toLowerCase(original);
            int type = Character.getType(symbol);
            if (type == Character.FORMAT || type == Character.NON_SPACING_MARK || type == Character.ENCLOSING_MARK) {
                return;
            }
            boolean number = type == Character.LETTER_NUMBER || type == Character.OTHER_NUMBER;
            if (Character.isSupplementaryCodePoint(symbol) || !number && !Character.isLetterOrDigit(symbol)) {
                result.append(' ');
                return;
            }
            int index = latin ? SIMILAR.indexOf(symbol) : -1;
            result.append(index < 0 ? (char) symbol : LATIN.charAt(index));
        });
        return result.toString();
    }

    private static boolean claims(String plain, String name, String[] inside, String[] endings) {
        String joined = plain.replace(" ", "");
        for (String part : inside) {
            if (joined.contains(part)) {
                return true;
            }
        }
        for (String word : plain.split(" ")) {
            if (word.equals(name)) {
                return true;
            }
            for (String ending : endings) {
                if (word.startsWith(name + ending)) {
                    return true;
                }
            }
        }
        return false;
    }
}
