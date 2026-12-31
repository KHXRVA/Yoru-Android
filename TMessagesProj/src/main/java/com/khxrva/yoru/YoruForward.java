package com.khxrva.yoru;

import org.telegram.messenger.MessageObject;

import java.util.List;

import xyz.nextalone.nagram.NaConfig;

public final class YoruForward {

    private YoruForward() {
    }

    public static boolean hidesReplies(List<MessageObject> messages) {
        if (!NaConfig.INSTANCE.getHideReplyOnForward().Bool()) {
            return false;
        }
        for (MessageObject message : messages) {
            if (message != null && message.messageOwner != null && message.messageOwner.reply_to != null) {
                return true;
            }
        }
        return false;
    }
}
