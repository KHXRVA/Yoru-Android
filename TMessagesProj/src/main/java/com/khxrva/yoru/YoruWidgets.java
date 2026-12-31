package com.khxrva.yoru;

import android.content.SharedPreferences;

import org.telegram.messenger.MessageObject;
import org.telegram.messenger.MessagesController;
import org.telegram.tgnet.TLRPC;

import xyz.nextalone.nagram.NaConfig;

public final class YoruWidgets {

    private static final String PREFIX = "yoruWidgets_";

    private YoruWidgets() {
    }

    public static boolean isDisabled() {
        return NaConfig.INSTANCE.getDisableBotWidgets().Bool();
    }

    public static boolean isAllowed(int account, long ownerId) {
        return !isDisabled() || ownerId != 0 && MessagesController.getMainSettings(account).getBoolean(PREFIX + ownerId, false);
    }

    public static boolean isAllowed(MessageObject message) {
        return !isDisabled() || message != null && isAllowed(message.currentAccount, owner(message));
    }

    public static void allow(int account, long ownerId, boolean value) {
        SharedPreferences.Editor editor = MessagesController.getMainSettings(account).edit();
        if (value) {
            editor.putBoolean(PREFIX + ownerId, true);
        } else {
            editor.remove(PREFIX + ownerId);
        }
        editor.apply();
    }

    public static long owner(MessageObject message) {
        TLRPC.Message source = message.messageOwner;
        if (source == null) {
            return 0;
        }
        if (source.via_bot_id != 0) {
            return source.via_bot_id;
        }
        if (source.fwd_from != null) {
            return source.fwd_from.from_id == null ? 0 : MessageObject.getPeerId(source.fwd_from.from_id);
        }
        return message.getFromChatId();
    }
}
