package com.khxrva.yoru;

import org.json.JSONArray;
import org.json.JSONObject;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

final class YoruUpdateFiles {

    private static final String DOWNLOADS = "https://github.com/KHXRVA/Yoru-Android/releases/download/";
    private static final Pattern FILE = Pattern.compile("-(\\d{10})\\.apk$");

    private YoruUpdateFiles() {
    }

    private static boolean isPlugins(String name) {
        return name.contains("-plugin-") || name.contains("-full-");
    }

    static String find(JSONArray assets, long built, boolean plugins, String[] abis) {
        if (assets == null) {
            return null;
        }
        for (int pass = 0; pass <= abis.length; pass++) {
            String abi = pass < abis.length ? abis[pass] : "universal";
            for (int i = 0; i < assets.length(); i++) {
                JSONObject asset = assets.optJSONObject(i);
                String name = asset == null ? "" : asset.optString("name");
                Matcher matcher = FILE.matcher(name);
                if (!matcher.find() || Long.parseLong(matcher.group(1)) <= built || isPlugins(name) != plugins || !name.contains("-" + abi + "-")) {
                    continue;
                }
                String url = asset.optString("browser_download_url");
                if (url.startsWith(DOWNLOADS)) {
                    return url;
                }
            }
        }
        return null;
    }
}
