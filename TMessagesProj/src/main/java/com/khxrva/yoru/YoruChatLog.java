package com.khxrva.yoru;

import android.text.TextUtils;

import org.telegram.messenger.ContactsController;
import org.telegram.messenger.LocaleController;
import org.telegram.messenger.MessageObject;
import org.telegram.messenger.MessagesController;
import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.*;

import java.util.List;

public final class YoruChatLog {

    private YoruChatLog() {
    }

    public static String build(int account, List<MessageObject> messages) {
        StringBuilder result = new StringBuilder();
        for (MessageObject message : messages) {
            CharSequence text = !TextUtils.isEmpty(message.caption) ? message.caption : message.messageText;
            if (TextUtils.isEmpty(text)) {
                continue;
            }
            if (result.length() > 0) {
                result.append("\n");
            }
            result.append("[").append(LocaleController.getInstance().getFormatterYear().format(message.messageOwner.date * 1000L)).append(" ").append(LocaleController.getInstance().getFormatterDay().format(message.messageOwner.date * 1000L)).append("] ");
            result.append(name(account, message)).append(": ").append(text);
        }
        return result.toString();
    }

    private static String name(int account, MessageObject message) {
        long id = message.getFromChatId();
        if (id > 0) {
            TLGen_User user = MessagesController.getInstance(account).getUser(id);
            return user == null ? String.valueOf(id) : ContactsController.formatName(user);
        }
        TLGen_Chat chat = MessagesController.getInstance(account).getChat(-id);
        return chat == null ? String.valueOf(id) : chat.title;
    }
}
