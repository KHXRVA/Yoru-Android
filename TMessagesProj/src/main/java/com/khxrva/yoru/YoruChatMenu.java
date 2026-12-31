package com.khxrva.yoru;

import static org.telegram.messenger.LocaleController.getString;

import org.telegram.messenger.R;
import org.telegram.messenger.UserObject;
import org.telegram.ui.ActionBar.ActionBarMenuSubItem;
import org.telegram.ui.ChatActivity;

public final class YoruChatMenu {

    public interface Adder {
        ActionBarMenuSubItem add(int icon, CharSequence text);
    }

    private YoruChatMenu() {
    }

    public static void add(ChatActivity fragment, long dialogId, Runnable dismiss, Adder adder) {
        int account = fragment.getCurrentAccount();
        ActionBarMenuSubItem first = adder.add(0, "");
        updateFirst(first, account, dialogId);
        first.setOnClickListener(view -> {
            YoruFirstOnly.set(account, dialogId, !YoruFirstOnly.isOn(account, dialogId));
            updateFirst(first, account, dialogId);
            if (dismiss != null) {
                dismiss.run();
            }
        });
        if (YoruWidgets.isDisabled() && UserObject.isBot(fragment.getCurrentUser())) {
            ActionBarMenuSubItem widgets = adder.add(0, "");
            updateWidgets(widgets, account, dialogId);
            widgets.setOnClickListener(view -> {
                YoruWidgets.allow(account, dialogId, !YoruWidgets.isAllowed(account, dialogId));
                updateWidgets(widgets, account, dialogId);
                if (dismiss != null) {
                    dismiss.run();
                }
            });
        }
    }

    private static void updateFirst(ActionBarMenuSubItem item, int account, long dialogId) {
        boolean on = YoruFirstOnly.isOn(account, dialogId);
        item.setTextAndIcon(getString(on ? R.string.YoruNotifyAll : R.string.YoruNotifyFirstOnly), on ? R.drawable.msg_unmute : R.drawable.msg_mute);
    }

    private static void updateWidgets(ActionBarMenuSubItem item, int account, long dialogId) {
        boolean allowed = YoruWidgets.isAllowed(account, dialogId);
        item.setTextAndIcon(getString(allowed ? R.string.YoruWidgetsForbid : R.string.YoruWidgetsAllow), allowed ? R.drawable.msg_block : R.drawable.msg_bot);
    }
}
