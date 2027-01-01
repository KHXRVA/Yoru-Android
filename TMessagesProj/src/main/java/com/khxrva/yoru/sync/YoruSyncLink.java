package com.khxrva.yoru.sync;

import android.content.Intent;
import android.net.Uri;

public final class YoruSyncLink {

    private static final String ACTION = "com.khxrva.yoru.SYNC_KEY";

    private static String pending;

    private YoruSyncLink() {
    }

    public static void hide(Intent intent, boolean restore) {
        Uri data = intent == null ? null : intent.getData();
        if (data == null || !YoruSyncKey.PREFIX.equalsIgnoreCase(data.getScheme())) {
            return;
        }
        boolean repeated = restore || (intent.getFlags() & Intent.FLAG_ACTIVITY_LAUNCHED_FROM_HISTORY) != 0;
        pending = repeated || !Intent.ACTION_VIEW.equals(intent.getAction()) ? null : data.toString();
        intent.setData(null);
        intent.setAction(ACTION);
    }

    public static String take(Intent intent) {
        if (intent == null || !ACTION.equals(intent.getAction())) {
            return null;
        }
        String text = pending;
        pending = null;
        return text;
    }
}
