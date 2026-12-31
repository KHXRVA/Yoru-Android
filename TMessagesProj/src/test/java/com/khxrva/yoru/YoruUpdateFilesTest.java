package com.khxrva.yoru;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNull;

import org.json.JSONArray;
import org.json.JSONObject;
import org.junit.Test;

public class YoruUpdateFilesTest {

    private static final String BASE = "https://github.com/KHXRVA/Yoru-Android/releases/download/v1/";
    private static final String[] ABIS = {"arm64-v8a", "armeabi-v7a"};

    private static JSONArray assets(String... names) throws Exception {
        JSONArray result = new JSONArray();
        for (String name : names) {
            result.put(new JSONObject().put("name", name).put("browser_download_url", BASE + name));
        }
        return result;
    }

    @Test
    public void picksOwnFlavorAndAbi() throws Exception {
        JSONArray list = assets("Yoru-13.4.6-abc1234-normal-arm64-v8a-1800000000.apk", "Yoru-13.4.6-abc1234-plugin-armeabi-v7a-1800000000.apk", "Yoru-13.4.6-abc1234-plugin-arm64-v8a-1800000000.apk", "Yoru-13.4.6-abc1234-normal-universal-1800000000.apk");
        assertEquals(BASE + "Yoru-13.4.6-abc1234-plugin-arm64-v8a-1800000000.apk", YoruUpdateFiles.find(list, 1700000000L, true, ABIS));
        assertEquals(BASE + "Yoru-13.4.6-abc1234-normal-arm64-v8a-1800000000.apk", YoruUpdateFiles.find(list, 1700000000L, false, ABIS));
        assertEquals(BASE + "Yoru-13.4.6-abc1234-normal-universal-1800000000.apk", YoruUpdateFiles.find(list, 1700000000L, false, new String[]{"x86_64"}));
    }

    @Test
    public void ignoresSameAndOlderBuilds() throws Exception {
        JSONArray list = assets("Yoru-13.4.6-abc1234-plugin-arm64-v8a-1800000000.apk", "notes.txt");
        assertNull(YoruUpdateFiles.find(list, 1800000000L, true, ABIS));
        assertNull(YoruUpdateFiles.find(null, 0L, true, ABIS));
    }

    @Test
    public void ignoresForeignLinks() throws Exception {
        JSONArray list = new JSONArray().put(new JSONObject().put("name", "Yoru-1-a-plugin-arm64-v8a-1800000000.apk").put("browser_download_url", "https://example.com/a.apk"));
        assertNull(YoruUpdateFiles.find(list, 0L, true, ABIS));
    }
}
