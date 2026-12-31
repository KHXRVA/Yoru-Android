package com.khxrva.yoru;

import android.content.SharedPreferences;

import org.telegram.messenger.MessageObject;
import org.telegram.messenger.MessagesController;

import java.util.List;

public final class YoruFirstOnly {

    private static final String PREFIX = "yoruFirstOnly_";

    private YoruFirstOnly() {
    }

    public static boolean isOn(int account, long dialogId) {
        return MessagesController.getNotificationsSettings(account).getBoolean(PREFIX + dialogId, false);
    }

    public static void set(int account, long dialogId, boolean value) {
        SharedPreferences.Editor editor = MessagesController.getNotificationsSettings(account).edit();
        if (value) {
            editor.putBoolean(PREFIX + dialogId, true);
        } else {
            editor.remove(PREFIX + dialogId);
        }
        editor.apply();
    }

    public static boolean hasUnread(List<MessageObject> messages, long dialogId) {
        for (MessageObject message : messages) {
            if (message.getDialogId() == dialogId && !message.isReactionPush && !message.isStoryReactionPush) {
                return true;
            }
        }
        return false;
    }
}
