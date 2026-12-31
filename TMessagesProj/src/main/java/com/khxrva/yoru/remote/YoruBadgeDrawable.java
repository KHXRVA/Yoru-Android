package com.khxrva.yoru.remote;

import static org.telegram.messenger.AndroidUtilities.dp;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.PixelFormat;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;

import org.telegram.messenger.R;

public final class YoruBadgeDrawable extends Drawable implements Drawable.Callback {

    private static final int SIZE = 20;
    private static final int GAP = 4;

    private final Drawable other;
    private final Drawable icon;
    private final YoruRemoteConfig.Badge badge;

    private YoruBadgeDrawable(Context context, Drawable other, YoruRemoteConfig.Badge badge) {
        this.other = other;
        this.badge = badge;
        icon = icon(context, badge);
        if (other != null) {
            other.setCallback(this);
        }
    }

    public static Drawable join(Context context, Drawable current, Drawable other, YoruRemoteConfig.Badge badge) {
        if (badge == null) {
            return other;
        }
        if (current instanceof YoruBadgeDrawable && ((YoruBadgeDrawable) current).other == other && ((YoruBadgeDrawable) current).badge == badge) {
            return current;
        }
        return new YoruBadgeDrawable(context, other, badge);
    }

    public static Drawable icon(Context context, YoruRemoteConfig.Badge badge) {
        int id;
        switch (badge.icon) {
            case "heart":
                id = R.drawable.yoru_badge_heart;
                break;
            case "star":
                id = R.drawable.yoru_badge_star;
                break;
            case "moon":
                id = R.drawable.yoru_badge_moon;
                break;
            case "bug":
                id = R.drawable.yoru_badge_bug;
                break;
            case "crown":
                id = R.drawable.yoru_badge_crown;
                break;
            default:
                id = R.drawable.yoru_badge_torii;
                break;
        }
        return seal(context, id, badge.color);
    }

    public static Drawable verified(Context context) {
        return seal(context, R.drawable.yoru_badge_torii, 0xFFE5383B);
    }

    private static Drawable seal(Context context, int picture, int color) {
        Drawable seal = ContextCompat.getDrawable(context, R.drawable.yoru_badge_seal).mutate();
        seal.setColorFilter(new PorterDuffColorFilter(color, PorterDuff.Mode.SRC_IN));
        return new Seal(seal, ContextCompat.getDrawable(context, picture).mutate());
    }

    private static final class Seal extends LayerDrawable {

        Seal(Drawable seal, Drawable picture) {
            super(new Drawable[]{seal, picture});
        }

        @Override
        public void setColorFilter(@Nullable ColorFilter colorFilter) {
        }
    }

    @Override
    public void draw(@NonNull Canvas canvas) {
        float scale = getBounds().width() / (float) getIntrinsicWidth();
        int x = getBounds().left;
        int y = getBounds().centerY();
        if (other != null) {
            int width = (int) (other.getIntrinsicWidth() * scale);
            int height = (int) (other.getIntrinsicHeight() * scale);
            other.setBounds(x, y - height / 2, x + width, y - height / 2 + height);
            other.draw(canvas);
        }
        int size = (int) (dp(SIZE) * scale);
        int right = getBounds().right;
        icon.setBounds(right - size, y - size / 2, right, y - size / 2 + size);
        icon.draw(canvas);
    }

    @Override
    public int getIntrinsicWidth() {
        return dp(SIZE) + (other == null ? 0 : other.getIntrinsicWidth() + dp(GAP));
    }

    @Override
    public int getIntrinsicHeight() {
        return Math.max(dp(SIZE), other == null ? 0 : other.getIntrinsicHeight());
    }

    @Override
    public void setAlpha(int alpha) {
        icon.setAlpha(alpha);
        if (other != null) {
            other.setAlpha(alpha);
        }
    }

    @Override
    public void setColorFilter(@Nullable ColorFilter colorFilter) {
    }

    @Override
    public int getOpacity() {
        return PixelFormat.TRANSLUCENT;
    }

    @Override
    public void invalidateDrawable(@NonNull Drawable who) {
        invalidateSelf();
    }

    @Override
    public void scheduleDrawable(@NonNull Drawable who, @NonNull Runnable what, long when) {
        scheduleSelf(what, when);
    }

    @Override
    public void unscheduleDrawable(@NonNull Drawable who, @NonNull Runnable what) {
        unscheduleSelf(what);
    }
}
