package com.khxrva.yoru.remote;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

public final class YoruRemoteConfig {

    private static final String SYSTEM = "android";

    public static final class Badge {
        public final String icon;
        public final int color;
        final String ru;
        final String en;

        Badge(JSONObject object) throws JSONException {
            icon = object.getString("icon");
            int rgb;
            try {
                rgb = Integer.parseInt(object.getString("color"), 16);
            } catch (NumberFormatException e) {
                rgb = 0xE5383B;
            }
            color = 0xFF000000 | rgb;
            ru = object.getString("ru");
            en = object.getString("en");
        }
    }

    public static final class News {
        public final String id;
        public final String title;
        public final String text;
        public final String url;

        News(String id, String title, String text, String url) {
            this.id = id;
            this.title = title;
            this.text = text;
            this.url = url;
        }
    }

    private static final class Notice {
        String id;
        long from;
        long until;
        String url;
        String ruTitle;
        String ruText;
        String enTitle;
        String enText;
        Set<Long> only;
    }

    private static final class Off {
        String feature;
        int min;
        int max;
        long until;
        String ru;
        String en;
        Set<Long> only;
    }

    final long time;
    final String support;
    final List<String> bots = new ArrayList<>();
    final Map<Long, Badge> badges = new HashMap<>();
    private final Set<String> approvedPlugins = new HashSet<>();
    private final Map<String, String[]> blockedPlugins = new HashMap<>();
    private final List<Notice> notices = new ArrayList<>();
    private final List<Off> switches = new ArrayList<>();
    private int versionBuild;
    private String versionName;
    private String versionUrl;
    private String versionRu;
    private String versionEn;
    private Set<Long> versionOnly;

    private YoruRemoteConfig(JSONObject object) throws JSONException {
        time = object.getLong("t");
        support = object.getString("support");
        JSONArray names = object.getJSONArray("bots");
        for (int i = 0; i < names.length(); i++) {
            if (!names.getString(i).isEmpty()) {
                bots.add(names.getString(i));
            }
        }
        JSONObject people = object.getJSONObject("people");
        JSONArray list = object.getJSONArray("badges");
        for (int i = 0; i < list.length(); i++) {
            Badge badge = new Badge(list.getJSONObject(i));
            JSONArray ids = people.optJSONArray(list.getJSONObject(i).getString("id"));
            for (int j = 0; ids != null && j < ids.length(); j++) {
                badges.putIfAbsent(ids.getLong(j), badge);
            }
        }
        list = object.getJSONArray("news");
        for (int i = 0; i < list.length(); i++) {
            JSONObject item = list.getJSONObject(i);
            if (!isHere(item)) {
                continue;
            }
            Notice notice = new Notice();
            notice.id = item.getString("id");
            notice.from = item.getLong("from");
            notice.until = item.getLong("until");
            notice.url = item.getString("url");
            notice.ruTitle = item.getJSONObject("ru").getString("title");
            notice.ruText = item.getJSONObject("ru").getString("text");
            notice.enTitle = item.getJSONObject("en").getString("title");
            notice.enText = item.getJSONObject("en").getString("text");
            notice.only = only(item);
            notices.add(notice);
        }
        list = object.getJSONArray("off");
        for (int i = 0; i < list.length(); i++) {
            JSONObject item = list.getJSONObject(i);
            if (!isHere(item)) {
                continue;
            }
            Off off = new Off();
            off.feature = item.getString("f");
            off.min = item.getInt("min");
            off.max = item.getInt("max");
            off.until = item.getLong("until");
            off.ru = item.getString("ru");
            off.en = item.getString("en");
            off.only = only(item);
            switches.add(off);
        }
        JSONObject version = object.getJSONObject("versions").optJSONObject(SYSTEM);
        if (version != null) {
            versionBuild = version.getInt("build");
            versionName = version.getString("name");
            versionUrl = version.getString("url");
            versionRu = version.getString("ru");
            versionEn = version.getString("en");
            versionOnly = only(version);
        }
        JSONObject plugins = object.optJSONObject("plugins");
        if (plugins != null) {
            readPlugins(plugins);
        }
    }

    private void readPlugins(JSONObject plugins) {
        JSONArray list = plugins.optJSONArray("ok");
        for (int i = 0; list != null && i < list.length(); i++) {
            if (isHash(list.opt(i))) {
                approvedPlugins.add((String) list.opt(i));
            }
        }
        list = plugins.optJSONArray("bad");
        for (int i = 0; list != null && i < list.length(); i++) {
            JSONObject item = list.optJSONObject(i);
            if (item != null && isHash(item.opt("h"))) {
                blockedPlugins.put((String) item.opt("h"), new String[]{item.optString("ru"), item.optString("en")});
            }
        }
    }

    private static boolean isHash(Object value) {
        return value instanceof String && ((String) value).matches("[0-9a-f]{64}");
    }

    YoruPluginTrust trust(String hash, String author) {
        if (blockedPlugins.containsKey(hash)) {
            return YoruPluginTrust.BLOCKED;
        }
        if (approvedPlugins.contains(hash)) {
            return YoruPluginTrust.VERIFIED;
        }
        return YoruPluginTrust.claimsYoru(author) ? YoruPluginTrust.IMPOSTOR : YoruPluginTrust.UNKNOWN;
    }

    String blockedText(String hash, boolean russian) {
        String[] text = blockedPlugins.get(hash);
        return text == null ? "" : text[russian || text[1].isEmpty() ? 0 : 1];
    }

    static YoruRemoteConfig parse(String text) {
        try {
            return new YoruRemoteConfig(new JSONObject(text));
        } catch (JSONException e) {
            return null;
        }
    }

    private static boolean isHere(JSONObject item) throws JSONException {
        JSONArray systems = item.getJSONArray("os");
        for (int i = 0; i < systems.length(); i++) {
            if (SYSTEM.equals(systems.getString(i))) {
                return true;
            }
        }
        return false;
    }

    private static Set<Long> only(JSONObject item) throws JSONException {
        if (item.isNull("only")) {
            return null;
        }
        JSONArray ids = item.getJSONArray("only");
        Set<Long> result = new HashSet<>();
        for (int i = 0; i < ids.length(); i++) {
            result.add(ids.getLong(i));
        }
        return result;
    }

    private static boolean isShown(Set<Long> only, Set<Long> accounts) {
        if (only == null) {
            return true;
        }
        for (long id : accounts) {
            if (only.contains(id)) {
                return true;
            }
        }
        return false;
    }

    List<News> news(boolean russian, int build, Set<Long> accounts, long now, String versionTitle) {
        List<News> result = new ArrayList<>();
        if (versionName != null && versionBuild > build && isShown(versionOnly, accounts)) {
            result.add(new News("version-" + versionBuild, versionTitle.replace("{name}", versionName), russian ? versionRu : versionEn, versionUrl));
        }
        for (Notice notice : notices) {
            if (notice.from <= now && notice.until > now && isShown(notice.only, accounts)) {
                result.add(new News(notice.id + "-" + notice.from, russian ? notice.ruTitle : notice.enTitle, russian ? notice.ruText : notice.enText, notice.url));
            }
        }
        return result;
    }

    String offText(String feature, boolean russian, int build, Set<Long> accounts, long now) {
        for (Off off : switches) {
            if (off.feature.equals(feature) && now < off.until && build >= off.min && (off.max == 0 || build <= off.max) && isShown(off.only, accounts)) {
                return russian ? off.ru : off.en;
            }
        }
        return null;
    }
}
