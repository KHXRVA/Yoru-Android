package com.khxrva.yoru;

import android.os.Build;

import org.json.JSONArray;
import org.json.JSONObject;
import org.telegram.messenger.BuildConfig;
import org.telegram.messenger.FileLog;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.*;

import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.nio.charset.StandardCharsets;

public final class YoruUpdates {

    private static final String RELEASES = "https://api.github.com/repos/KHXRVA/Yoru-Android/releases?per_page=10";
    private static final int TIMEOUT = 15000;
    private static final int MAX_SIZE = 2 * 1024 * 1024;

    public interface Callback {
        void run(TLGen_help_AppUpdate_appUpdate update, String error);
    }

    private YoruUpdates() {
    }

    public static void check(boolean beta, Callback callback) {
        Utilities.globalQueue.postRunnable(() -> {
            TLGen_help_AppUpdate_appUpdate update = null;
            String error = null;
            try {
                update = find(new JSONArray(load()), beta, BuildConfig.BUILD_TIMESTAMP, "plugin".equals(BuildConfig.FLAVOR), Build.SUPPORTED_ABIS);
            } catch (Exception e) {
                FileLog.e(e);
                error = e.getClass().getSimpleName();
            }
            callback.run(update, error);
        });
    }

    private static String load() throws Exception {
        HttpURLConnection connection = (HttpURLConnection) new URL(RELEASES).openConnection();
        try {
            connection.setConnectTimeout(TIMEOUT);
            connection.setReadTimeout(TIMEOUT);
            connection.setRequestProperty("Accept", "application/vnd.github+json");
            connection.setRequestProperty("User-Agent", "Yoru");
            if (connection.getResponseCode() == HttpURLConnection.HTTP_NOT_FOUND) {
                return "[]";
            }
            ByteArrayOutputStream result = new ByteArrayOutputStream();
            try (InputStream stream = connection.getInputStream()) {
                byte[] buffer = new byte[8192];
                int read;
                while ((read = stream.read(buffer)) > 0) {
                    result.write(buffer, 0, read);
                    if (result.size() > MAX_SIZE) {
                        throw new IllegalStateException();
                    }
                }
            }
            return new String(result.toByteArray(), StandardCharsets.UTF_8);
        } finally {
            connection.disconnect();
        }
    }

    static TLGen_help_AppUpdate_appUpdate find(JSONArray releases, boolean beta, long built, boolean plugins, String[] abis) {
        for (int i = 0; i < releases.length(); i++) {
            JSONObject release = releases.optJSONObject(i);
            if (release == null || release.optBoolean("draft") || release.optBoolean("prerelease") && !beta) {
                continue;
            }
            String url = YoruUpdateFiles.find(release.optJSONArray("assets"), built, plugins, abis);
            if (url == null) {
                continue;
            }
            TLGen_help_AppUpdate_appUpdate update = new TLGen_help_AppUpdate_appUpdate();
            update.version = release.optString("tag_name");
            update.text = release.optString("body");
            update.url = url;
            update.flags |= 4;
            return update;
        }
        return null;
    }
}
