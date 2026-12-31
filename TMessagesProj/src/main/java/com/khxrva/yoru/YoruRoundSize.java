package com.khxrva.yoru;

import android.content.Context;

import org.telegram.messenger.AndroidUtilities;
import org.telegram.messenger.ApplicationLoader;
import org.telegram.messenger.NotificationCenter;

public final class YoruRoundSize {

    private static final int[] PERCENTS = {40, 50, 60, 70, 80, 90};
    private static final int DEFAULT = 2;

    private YoruRoundSize() {
    }

    public static float scale() {
        Context context = ApplicationLoader.applicationContext;
        int index = DEFAULT;
        if (context != null) {
            try {
                index = context.getSharedPreferences("nkmrcfg", Context.MODE_PRIVATE).getInt("RoundVideoSize", DEFAULT);
            } catch (ClassCastException ignored) {
            }
        }
        return PERCENTS[Math.max(0, Math.min(PERCENTS.length - 1, index))] / 100f;
    }

    public static String[] titles() {
        String[] result = new String[PERCENTS.length];
        for (int i = 0; i < result.length; i++) {
            result[i] = Math.round(PERCENTS[i] * 100f / PERCENTS[DEFAULT]) + "%";
        }
        return result;
    }

    public static void changed(Context context) {
        AndroidUtilities.roundMessageSize = 0;
        AndroidUtilities.checkDisplaySize(context == null ? ApplicationLoader.applicationContext : context, null);
        NotificationCenter.getGlobalInstance().postNotificationName(NotificationCenter.reloadInterface);
    }
}
