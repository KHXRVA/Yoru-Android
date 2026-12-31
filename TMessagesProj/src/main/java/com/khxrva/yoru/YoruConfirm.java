package com.khxrva.yoru;

import static org.telegram.messenger.LocaleController.getString;

import android.app.Activity;

import org.telegram.messenger.R;
import org.telegram.ui.ActionBar.AlertDialog;
import org.telegram.ui.ActionBar.Theme;

import xyz.nextalone.nagram.NaConfig;

public final class YoruConfirm {

    private YoruConfirm() {
    }

    public static void sticker(Activity activity, Theme.ResourcesProvider resourcesProvider, Runnable send) {
        ask(NaConfig.INSTANCE.getConfirmSticker().Bool(), R.string.YoruConfirmSticker, activity, resourcesProvider, send);
    }

    public static void gif(Activity activity, Theme.ResourcesProvider resourcesProvider, Runnable send) {
        ask(NaConfig.INSTANCE.getConfirmGif().Bool(), R.string.YoruConfirmGif, activity, resourcesProvider, send);
    }

    private static void ask(boolean needed, int text, Activity activity, Theme.ResourcesProvider resourcesProvider, Runnable send) {
        if (!needed || activity == null) {
            send.run();
            return;
        }
        new AlertDialog.Builder(activity, resourcesProvider)
                .setTitle(getString(R.string.AppName))
                .setMessage(getString(text))
                .setPositiveButton(getString(R.string.Send), (dialog, which) -> send.run())
                .setNegativeButton(getString(R.string.Cancel), null)
                .show();
    }
}
