package com.khxrva.yoru;

import static org.telegram.messenger.AndroidUtilities.dp;
import static org.telegram.messenger.LocaleController.formatString;
import static org.telegram.messenger.LocaleController.getString;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;

import org.telegram.messenger.DialogObject;
import org.telegram.messenger.MessageObject;
import org.telegram.messenger.R;
import org.telegram.messenger.RichMessageLayout;
import org.telegram.ui.Cells.ChatMessageCell;
import org.telegram.ui.Components.UnsupportedBlockDrawable;

public final class YoruBlockedWidget extends RichMessageLayout.RichBlock implements Drawable.Callback {

    private final UnsupportedBlockDrawable drawable;
    private final Paint background = new Paint(Paint.ANTI_ALIAS_FLAG);
    private final int height;

    public YoruBlockedWidget(RichMessageLayout root, Rect padding, int maxWidth) {
        super(root, padding, maxWidth);
        background.setColor(0x99000000);
        drawable = new UnsupportedBlockDrawable(null);
        drawable.setCallback(this);
        drawable.setTitle(getString(R.string.YoruWidgetBlocked));
        MessageObject message = root.messageObject;
        long owner = message == null ? 0 : YoruWidgets.owner(message);
        drawable.setSubtitle(formatString(R.string.YoruWidgetBlockedText, message == null || owner == 0 ? "" : DialogObject.getName(message.currentAccount, owner)));
        drawable.setButtonText(getString(R.string.YoruWidgetAllow));
        drawable.setOnClickListener(this::allow);
        height = drawable.measure(this.maxWidth);
    }

    private void allow() {
        MessageObject message = root.messageObject;
        long owner = message == null ? 0 : YoruWidgets.owner(message);
        if (owner == 0) {
            return;
        }
        ChatMessageCell cell = root.getCell();
        ChatMessageCell.ChatMessageCellDelegate delegate = root.getDelegate();
        YoruWidgets.allow(message.currentAccount, owner, true);
        message.rebuildWidget();
        if (cell != null && delegate != null) {
            delegate.forceUpdateNoAnimation(cell, false, false);
        }
    }

    @Override
    public int getHeight() {
        return padding.top + height + padding.bottom;
    }

    @Override
    public void draw(Canvas canvas) {
        canvas.drawRoundRect(padding.left, padding.top, padding.left + maxWidth, padding.top + height, dp(12), dp(12), background);
        drawable.setBounds(padding.left, padding.top, padding.left + maxWidth, padding.top + height);
        drawable.draw(canvas);
    }

    @Override
    protected boolean onTouchEvent(MotionEvent event) {
        return view != null ? drawable.onTouchEvent(view, event) : super.onTouchEvent(event);
    }

    @Override
    public void invalidateDrawable(Drawable who) {
        if (view != null) {
            view.invalidate();
        }
    }

    @Override
    public void scheduleDrawable(Drawable who, Runnable what, long when) {
    }

    @Override
    public void unscheduleDrawable(Drawable who, Runnable what) {
    }
}
