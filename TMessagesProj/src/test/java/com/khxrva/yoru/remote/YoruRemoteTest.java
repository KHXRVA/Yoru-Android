package com.khxrva.yoru.remote;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertNotNull;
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
import java.util.Collections;
import java.util.List;
import java.util.Set;

public class YoruRemoteTest {

    private static final String ROOT = "MFkwEwYHKoZIzj0CAQYIKoZIzj0DAQcDQgAEd1lAbfRR7N/+PnudQkMvAtXmiQ041e811bCBXUtS2vFR1+lHJxb3BrrzQQJTwkWg1ajrPzz/gMwgwbUR8+/bdA==";
    private static final String OTHER_ROOT = "MFkwEwYHKoZIzj0CAQYIKoZIzj0DAQcDQgAEk/Roz6Ka9YRfHUOMA7BGrcGAkku+3eXGns9iuw09p3WyWGo+USLLd7C0Rwd8+eTR9EOt33T7Oin7ygEi98pBiQ==";
    private static final List<String> TEXTS = Arrays.asList(
            "1/1:synmlpbzfztP3faF+hLkNZkEAhxfZj8IDH8x/QBkpQFSQ8x3Ggee1EQIWNORb4p+iaDWwF2o63+1IxMukerpemn7UTqwA10GdadvPzKC0dGiBnfCuHBs26FJedaGktWzCOPv9c9NPdDLq7X2Sc7aweTdN8I2tWzxKiWWpNkkRnXd5e1saYpZrNuj1UrTiD5TKRcIdjNU0xLrLtLJej1nj/vd9mtaO+jQos6k6S/7b8wtC5Qd9kZZvhGKXqy5JYIbuXwJlnNJVGlT5Nzc2UOazm9B6ks4fBcZDrjMjT4qSoqCuTdXvXd4icezrTdv5WWs7Ss3YtLj123bJ/+OK70kpUMwmS1qz6CdTgs4AjI8KqO7KdpxoLJA811PbeBSDzQHGrJiQAnz+0s8jKrOi4cHqZkH8X/WtI5Xgg4sQy61SCEuPqHzom7FRG3RhbHDpRxYUGghBhTsK4A5JCuu//JZB+rKNGtUgASeQjSYI0UXVt5LifjocOsLt5TlonxBKPresfg57xrH+qfAT1eE2QYnmc5KHCDnGp40XwsAdAeSOGMmXWOJtwIRcP8nonVARS921WfcGA6MlUJEumM22YzPsH0P6gNT9Jgt5mER+gqvfTiL8VMEZrUnOVSsD1Ojay4upj+TThOt5fjGE/TpCFEasamYYe5SckPm2xIL8WWCAau89N+T");
    private static final List<String> PARTS = Arrays.asList(
            "1/4:thZ6oq0DcUAXC9vEeKGXgY8lEvumSxb6wpuEHNSohXeNWoepHL6I2ZOFsL7UO9xOQ7y6UMRMwD6jy8cacD+iFmqY4/FhlEdQjKcw3AFDS28LllQV3vzMyiHJ4xPq4OX2Cpf6U90i59kEFW2EeV+9oxkK+85XbFPDDB8UxzyUZ4MiFsxa3LRipKI7blsNhIIU4CQNq7+m",
            "2/4:29z8rmnuKa+F/M5wdpQrSvIaHclUlesi89r6haA45Mi4LcBLgoJ7K9zGdX3OsFg2Fu7phDpTmno3zwOhGqynMdiwjDlZWQ5x+9y8aPnpe6gTOuUcI9RSv5uqawMejvx6J9Olrxt9hmXE8R6Xb61zKq5u8JxRgfDGhjFxmUWBDbiIBLLCh5Ge0L/Muq98POPLcNhQEJA5",
            "3/4:6RrdlW7n3f5g811Y1mEXEAH0vFEtN572RJ+4hCp59wLgpBB1C03B4x1a7wiJKKAtjSrBP4SedWEi+nYvanOUNrb1CHmAGuxkV1vBCe56oXx/Hm53yg6Ux37CeIOgik0THXASUDGNE/dFrB0F+YDgUk3dH6r0cwtCskAL8f1+V1HhdQTFckn8mJkq2M2CFxS6m/hPT8QV",
            "4/4:xAa0a9vGvI64aURpuCxymuj0s/HtHiOn0ph49xDoXzyx1yjErC1upYdlfyhNKRL3rnW4BNheWsx7pPYfL+sIXW5pZTg=");
    private static final List<String> FORGED = Arrays.asList(
            "1/4:mUieB8xOHZNq7WFjUqSAskVshodRK1j1Q5QQr0g9On7Siipcpgb/52yL1SSEEPEz0HAWymE2Alq5zDZLSYUfp8xlvFaFNmXRlqhB9MGDHFW9thY1CDgMOUIYIG2yRb/1dteRCP3HF1CMECv8XwZMRmTefVjcDA/rCb3s33iw6T7hXOzKZN4IGhzl3QvzevDCSFCFEMdf",
            "2/4:WiYUe++r1pDDDscN9P9poNU5yuHHrrfSv91a5ArgcShdUxW7+TG8zu/eho+5UDaKkC2fYeYUJN+JAaP0Ya3mOztzVZUJg6lPo8aqI9yccRlkmRymXWCyzu2j4dTF3Xm3eV96aC3bqzAS47zDWmDAQHkWTOKUl9G+u2lqRQ+z/qC5pl+ePXyh5CVVFCPJIv7wtwuHqR31",
            "3/4:59vkcnMe4M/sIha2Rm452pg9QKiKcWWOuOqcfwgBnRYHrcH3dPu69sbWrqstNb2EIJmeU+SaaepLfe+IslEn92HytqTBb2BksCnsd2wJbkbP0iJQjszxZfwAy2HsfcjyR1diSDSssQwwNV1R1Q+92WQdhSOemNiU/9fYuyjSzIZYTeO8qVBpd8n+pC625l2SKE76j6yp",
            "4/4:Gjs+x5XJy09MiD9+2jUDjebGERRuyZdV4oRKZ4vAMYIjiOcWgYc/2mcC2Jd5iJ9y+CpepCi/SAgFkdmxWwgWjdUHGg==");
    private static final List<String> RELEASE = Arrays.asList(
            "1/1:6ioGUaEqVP4mjGCvpTDEgwfvB/R1g7/60h/C6b0giafwb8GhutgOaXZ7ItSGQLgPBqhnRhKgyEQB6P1bqpYQ2x2bdFX5FqRLE7jN9fx832KPoQJzAXB741U2xbwiRl/FFo6GVBo/9F+BSiOo83lfh71XM+GeYngODouBalvzEbzr5s6XNoRN197HWwpTNgE30Nq5xovdkWSJAOjQFy2DRqaTP0v4fvRe5Ztti1JzG9NqzdVKTfZma+zMN1PXfkqzESTMp+ySAlKFjqGhNKTaQUTrpU+Ha7zSNO7ovftHi0jlUdNivniZvMfZZUffsaAqFb6EuFJ5v4phZ+bZuZfI3JRGen384Tjm38WE7/Tu+lCE1hMxedo77Y/Zctbeb2QtAG3I7dNYF60FMVNCQ1Il6J6svUBZtWdjAfF0CI6BkWYD/9uM9Kc2eDu1eIm/jDW9+f95iMWOwULyalKkNDXtzX0QMphGA/hzKvGpOAjvRRil+f6bCsScQXscgUcr8Q251kvh7zCcdE5GSHymIV+Ym5Xmhrr9tltJEGTq4ArkoohbtLzTuL1MD8qe4iv9B7WNd3fM3ODtCZcxDc5kCrvMRZnOLCOsx3U+Lmy74SiYEs1KN1jH60a+e9uiVx8zgznJbj/pOaKXhRMAd7w0pChRlURZjqJWaI0QsQdoHl3NFj6Y+JkVqdSrXhjhVw==");
    private static final Set<Long> NOBODY = Collections.emptySet();
    private static final Set<Long> OWNER = Collections.singleton(7L);

    @Test
    public void opens() throws Exception {
        YoruRemoteCodec.Answer answer = YoruRemoteCodec.open(TEXTS, ROOT, 1000, 0);
        assertNotNull(answer);
        assertEquals(3, answer.certificate);
        assertEquals("OneBot", new JSONObject(answer.body).getString("support"));
        List<String> reversed = new ArrayList<>(PARTS);
        Collections.reverse(reversed);
        YoruRemoteCodec.Answer joined = YoruRemoteCodec.open(reversed, ROOT, 1000, 3);
        assertNotNull(joined);
        assertEquals(answer.body, joined.body);
        assertNotNull(YoruRemoteConfig.parse(answer.body).badges.get(12L));
    }

    @Test
    public void opensReleaseKey() {
        assertNotNull(YoruRemoteCodec.open(RELEASE, 1600000000, 0));
        assertNull(YoruRemoteCodec.open(RELEASE, 1800000000, 0));
        assertNull(YoruRemoteCodec.open(TEXTS, 1000, 0));
    }

    @Test
    public void refuses() {
        assertNull(YoruRemoteCodec.open(TEXTS, OTHER_ROOT, 1000, 0));
        assertNull(YoruRemoteCodec.open(TEXTS, ROOT, 2000, 0));
        assertNull(YoruRemoteCodec.open(TEXTS, ROOT, 1000, 4));
        assertNull(YoruRemoteCodec.open(FORGED, ROOT, 1000, 0));
        assertNull(YoruRemoteCodec.open(PARTS.subList(0, PARTS.size() - 1), ROOT, 1000, 0));
        assertNull(YoruRemoteCodec.open(Collections.emptyList(), ROOT, 1000, 0));
        for (String broken : new String[]{"", "1/1:", "1/1:AAAA", "0/0:", "2/1:AAAA", "1/99999999:AAAA", "text", ":1/1", "1/1:" + "A".repeat(64)}) {
            assertNull(broken, YoruRemoteCodec.open(Collections.singletonList(broken), ROOT, 1000, 0));
        }
    }

    private static JSONObject text(String title) throws Exception {
        return new JSONObject().put("title", title).put("text", title + "!");
    }

    private static JSONObject body() throws Exception {
        JSONObject badge = new JSONObject().put("icon", "star").put("color", "0A0B0C").put("ru", "р").put("en", "e");
        JSONObject news = new JSONObject().put("id", "a").put("os", new JSONArray().put("ios").put("android")).put("from", 10).put("until", 20).put("url", "https://t.me/a").put("ru", text("да")).put("en", text("yes"));
        JSONObject off = new JSONObject().put("f", "sync").put("os", new JSONArray().put("android")).put("min", 5).put("max", 8).put("until", 20).put("ru", "").put("en", "fix");
        return new JSONObject().put("t", 1).put("new", true).put("support", "Help").put("bots", new JSONArray().put("").put("One"))
                .put("badges", new JSONArray().put(new JSONObject(badge.toString()).put("id", "first")).put(new JSONObject(badge.toString()).put("id", "second").put("icon", "bug").put("color", "?")))
                .put("people", new JSONObject().put("first", new JSONArray().put(5000000000L)).put("second", new JSONArray().put(5000000000L).put(2)).put("gone", new JSONArray().put(3)))
                .put("news", new JSONArray().put(news).put(new JSONObject(news.toString()).put("id", "b").put("os", new JSONArray().put("win"))).put(new JSONObject(news.toString()).put("id", "c").put("only", new JSONArray().put(7))))
                .put("versions", new JSONObject().put("android", new JSONObject().put("build", 9).put("name", "2.0").put("url", "u").put("ru", "р").put("en", "e")))
                .put("off", new JSONArray().put(off).put(new JSONObject(off.toString()).put("f", "shots").put("max", 0).put("only", new JSONArray().put(7))));
    }

    private static String ids(List<YoruRemoteConfig.News> news) {
        StringBuilder result = new StringBuilder();
        for (YoruRemoteConfig.News item : news) {
            result.append(item.id).append(' ');
        }
        return result.toString().trim();
    }

    @Test
    public void picksBadges() throws Exception {
        YoruRemoteConfig config = YoruRemoteConfig.parse(body().toString());
        assertEquals(Collections.singletonList("One"), config.bots);
        assertEquals("star", config.badges.get(5000000000L).icon);
        assertEquals(0xFF0A0B0C, config.badges.get(5000000000L).color);
        assertEquals("bug", config.badges.get(2L).icon);
        assertEquals(0xFFE5383B, config.badges.get(2L).color);
        assertNull(config.badges.get(3L));
    }

    @Test
    public void showsNews() throws Exception {
        YoruRemoteConfig config = YoruRemoteConfig.parse(body().toString());
        assertEquals("a-10", ids(config.news(true, 9, NOBODY, 10, "")));
        assertEquals("a-10 c-10", ids(config.news(true, 9, OWNER, 19, "")));
        assertEquals("", ids(config.news(true, 9, OWNER, 20, "")));
        assertEquals("", ids(config.news(true, 9, OWNER, 9, "")));
        List<YoruRemoteConfig.News> news = config.news(false, 8, NOBODY, 10, "Yoru {name}");
        assertEquals("version-9 a-10", ids(news));
        assertEquals("Yoru 2.0", news.get(0).title);
        assertEquals("yes!", news.get(1).text);
        assertEquals("да", config.news(true, 9, NOBODY, 10, "").get(0).title);
    }

    @Test
    public void switchesOff() throws Exception {
        YoruRemoteConfig config = YoruRemoteConfig.parse(body().toString());
        assertEquals("fix", config.offText("sync", false, 5, NOBODY, 19));
        assertEquals("", config.offText("sync", true, 8, NOBODY, 19));
        assertNull(config.offText("sync", true, 4, NOBODY, 19));
        assertNull(config.offText("sync", true, 9, NOBODY, 19));
        assertNull(config.offText("sync", true, 5, NOBODY, 20));
        assertNull(config.offText("links", true, 5, NOBODY, 19));
        assertNull(config.offText("shots", true, 99, NOBODY, 19));
        assertEquals("fix", config.offText("shots", false, 99, OWNER, 19));
    }

    @Test
    public void checksPlugins() throws Exception {
        String good = "a".repeat(64);
        String bad = "b".repeat(64);
        String both = "c".repeat(64);
        String other = "d".repeat(64);
        JSONObject plugins = new JSONObject()
                .put("ok", new JSONArray().put(good).put(both).put(5).put("short").put("E".repeat(64)))
                .put("bad", new JSONArray().put("text").put(new JSONObject().put("ru", "р")).put(new JSONObject().put("h", bad).put("ru", "вирус").put("en", "virus")).put(new JSONObject().put("h", both).put("ru", "только")));
        YoruRemoteConfig config = YoruRemoteConfig.parse(body().put("plugins", plugins).toString());
        assertEquals(YoruPluginTrust.VERIFIED, config.trust(good));
        assertEquals(YoruPluginTrust.BLOCKED, config.trust(bad));
        assertEquals(YoruPluginTrust.BLOCKED, config.trust(both));
        assertEquals(YoruPluginTrust.UNKNOWN, config.trust(other));
        assertEquals(YoruPluginTrust.UNKNOWN, config.trust("E".repeat(64)));
        assertEquals(YoruPluginTrust.UNKNOWN, config.trust(null));
        assertEquals("вирус", config.blockedText(bad, true));
        assertEquals("virus", config.blockedText(bad, false));
        assertEquals("только", config.blockedText(both, false));
        assertEquals("", config.blockedText(other, true));
        for (Object broken : new Object[]{"text", 5, new JSONArray(), new JSONObject().put("ok", 1).put("bad", "x"), JSONObject.NULL}) {
            assertEquals(YoruPluginTrust.UNKNOWN, YoruRemoteConfig.parse(body().put("plugins", broken).toString()).trust(good));
        }
        assertEquals(YoruPluginTrust.UNKNOWN, YoruRemoteConfig.parse(body().toString()).trust(good));
    }

    @Test
    public void findsImpostors() {
        for (String name : new String[]{"YoruGram", "@YoruGram", "Yoru", "yoru", "YorugramChat", "@YorugramChat", "YoruHelp", "@YoruHelp_bot", "Yoru Gram", "Y o r u G r a m", "y.o.r.u.gram", "Y\u043Erugram", "\u0423\u043Eru", "Y0ruGram", "Yoru Team", "YoruTeam", "yoru_official", "by Yoru", "\u041F\u043B\u0430\u0433\u0438\u043D \u043E\u0442 Yoru", "\u041F\u0440\u043E\u0432\u0435\u0440\u043A\u0430 Yoru", "\u0419\u043E\u0440\u0443", "\u0419\u043E\u0440\u0443\u0413\u0440\u0430\u043C", "\u0439\u043E\u0440\u0443 \u0433\u0440\u0430\u043C", "\uFF39\uFF4F\uFF52\uFF55\uFF27\uFF52\uFF41\uFF4D", "Yo\u200Bru", "Y\u00F6rugram", "shxdw", "@shxdw, @other", "YORU", "Yoru!", "YoruPlugins", "\uD835\uDC18\uD835\uDC28\uD835\uDC2B\uD835\uDC2E\uD835\uDC06\uD835\uDC2B\uD835\uDC1A\uD835\uDC26", "\u03A5\u03BFru"}) {
            assertTrue(name, YoruPluginTrust.claimsYoru(name));
        }
        assertFalse(YoruPluginTrust.claimsYoru(null));
        for (String name : new String[]{"", "@someone", "Yoruichi", "Yoruba", "AyuGram", "exteraGram", "@mihailkotovski", "\u041F\u043E\u0433\u043E\u0434\u0430", "your plugin", "Your name", "shadow", "Mayor U", "\u0439\u043E\u0440\u0443\u043C", "Yor", "@immat0x1", "YoRHa", "Kaoru"}) {
            assertFalse(name, YoruPluginTrust.claimsYoru(name));
        }
    }

    @Test
    public void hashesFiles() throws Exception {
        File file = File.createTempFile("yoru", ".plugin");
        try {
            assertEquals("e3b0c44298fc1c149afbf4c8996fb92427ae41e4649b934ca495991b7852b855", YoruPluginTrust.hash(file));
            Files.write(file.toPath(), "abc".getBytes(StandardCharsets.UTF_8));
            assertEquals("ba7816bf8f01cfea414140de5dae2223b00361a396177a9cb410ff61f20015ad", YoruPluginTrust.hash(file));
        } finally {
            Files.delete(file.toPath());
        }
    }

    @Test
    public void refusesBrokenBody() throws Exception {
        assertNull(YoruRemoteConfig.parse(""));
        assertNull(YoruRemoteConfig.parse("[]"));
        for (String key : new String[]{"t", "support", "bots", "badges", "people", "news", "versions", "off"}) {
            JSONObject broken = body();
            broken.remove(key);
            assertNull(key, YoruRemoteConfig.parse(broken.toString()));
        }
        assertTrue(YoruRemoteConfig.parse(body().toString()).time == 1);
    }
}
