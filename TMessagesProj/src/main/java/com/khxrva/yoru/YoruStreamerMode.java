package com.khxrva.yoru;

import android.app.Activity;
import android.view.Window;
import android.view.WindowManager;

import xyz.nextalone.nagram.NaConfig;

public final class YoruStreamerMode {

    private YoruStreamerMode() {
    }

    public static boolean isOn() {
        return NaConfig.INSTANCE.getStreamerMode().Bool();
    }

    public static void apply(Window window) {
        if (window != null && isOn()) {
            window.addFlags(WindowManager.LayoutParams.FLAG_SECURE);
        }
    }

    public static void apply(WindowManager.LayoutParams params) {
        if (isOn()) {
            params.flags |= WindowManager.LayoutParams.FLAG_SECURE;
        } else {
            params.flags &= ~WindowManager.LayoutParams.FLAG_SECURE;
        }
    }

    public static void changed(Activity activity) {
        if (activity == null) {
            return;
        }
        if (isOn()) {
            activity.getWindow().addFlags(WindowManager.LayoutParams.FLAG_SECURE);
        } else {
            activity.getWindow().clearFlags(WindowManager.LayoutParams.FLAG_SECURE);
        }
    }
}
