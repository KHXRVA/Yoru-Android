package com.khxrva.yoru;

import static org.telegram.messenger.AndroidUtilities.dp;
import static org.telegram.messenger.LocaleController.getString;

import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.net.Uri;
import android.view.Gravity;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.util.TypedValue;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;

import androidx.core.content.FileProvider;

import com.khxrva.yoru.remote.YoruRemote;

import org.telegram.messenger.AndroidUtilities;
import org.telegram.messenger.ApplicationLoader;
import org.telegram.messenger.FileLoader;
import org.telegram.messenger.FileLog;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.LocaleController;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.MessageObject;
import org.telegram.messenger.R;
import org.telegram.messenger.Utilities;
import org.telegram.ui.ActionBar.BaseFragment;
import org.telegram.ui.ActionBar.BottomSheet;
import org.telegram.ui.ActionBar.Theme;
import org.telegram.ui.Cells.Messages.ChatItemType;
import org.telegram.ui.Cells.ChatMessageCell;
import org.telegram.ui.Cells.TextCheckCell;
import org.telegram.ui.Components.BulletinFactory;
import org.telegram.ui.Components.LayoutHelper;
import org.telegram.ui.Stories.recorder.ButtonWithCounterView;
import org.telegram.ui.Stories.recorder.StoryEntry;

import java.io.File;
import java.io.FileOutputStream;
import java.util.ArrayList;
import java.util.function.Consumer;

public final class YoruMessageShot extends BottomSheet {

    private static final long MAX_PIXELS = 24_000_000;
    private static final int STYLE_CLASSIC = 0;
    private static final int STYLE_CARDS = 1;
    private static final int STYLE_CODE = 2;
    private static final int[][] BACKGROUNDS = {
            null,
            {0xFF8E2DE2, 0xFFE100FF},
            {0xFF2193B0, 0xFF6DD5ED},
            {0xFFFF512F, 0xFFF09819},
            {0xFF11998E, 0xFF38EF7D},
            {0xFF0F2027, 0xFF2C5364},
            {0xFFEE9CA7, 0xFFFFDDE1},
    };

    private final BaseFragment fragment;
    private final ArrayList<MessageObject> messages;
    private final ArrayList<ChatMessageCell> cells = new ArrayList<>();
    private final LinearLayout picture;
    private final boolean group;
    private boolean anonymous;
    private int background;
    private int style = STYLE_CLASSIC;
    private boolean working;

    public static void show(BaseFragment fragment, ArrayList<MessageObject> messages, boolean group) {
        if (fragment.getParentActivity() == null || messages.isEmpty()) {
            return;
        }
        String off = YoruRemote.offText(YoruRemote.Feature.SHOTS);
        if (off != null) {
            BulletinFactory.of(fragment).createErrorBulletin(off).show();
            return;
        }
        fragment.showDialog(new YoruMessageShot(fragment, messages, group));
    }

    private YoruMessageShot(BaseFragment fragment, ArrayList<MessageObject> messages, boolean group) {
        super(fragment.getParentActivity(), false, fragment.getResourceProvider());
        this.fragment = fragment;
        this.messages = new ArrayList<>();
        for (MessageObject message : messages) {
            if (message == null || message.messageOwner == null || message.contentType != ChatItemType.MESSAGE) {
                continue;
            }
            MessageObject copy = new MessageObject(currentAccount, message.messageOwner, true, true);
            copy.replyMessageObject = message.replyMessageObject;
            this.messages.add(copy);
        }
        this.group = group;
        Context context = getContext();
        fixNavigationBar();
        setTitle(getString(R.string.YoruShot), true);

        picture = new Column(context) {
            @Override
            protected void dispatchDraw(Canvas canvas) {
                Drawable wallpaper = Theme.getCachedWallpaperNonBlocking();
                if (BACKGROUNDS[background] != null) {
                    GradientDrawable gradient = new GradientDrawable(GradientDrawable.Orientation.TL_BR, BACKGROUNDS[background]);
                    gradient.setBounds(0, 0, getWidth(), getHeight());
                    gradient.draw(canvas);
                } else if (wallpaper != null) {
                    canvas.save();
                    canvas.clipRect(0, 0, getWidth(), getHeight());
                    StoryEntry.drawBackgroundDrawable(canvas, wallpaper, getWidth(), getHeight());
                    canvas.restore();
                } else {
                    canvas.drawColor(Theme.getColor(Theme.key_chat_wallpaper, resourcesProvider));
                }
                super.dispatchDraw(canvas);
            }

            @Override
            public boolean onInterceptTouchEvent(MotionEvent event) {
                return true;
            }
        };
        picture.setOrientation(LinearLayout.VERTICAL);
        picture.setWillNotDraw(false);
        fill();

        ScrollView scroll = new ScrollView(context) {
            @Override
            protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
                super.onMeasure(widthMeasureSpec, View.MeasureSpec.makeMeasureSpec((int) (AndroidUtilities.displaySize.y * 0.55f), View.MeasureSpec.AT_MOST));
            }
        };
        scroll.addView(picture, new ViewGroup.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT));

        LinearLayout layout = new LinearLayout(context);
        layout.setOrientation(LinearLayout.VERTICAL);
        layout.addView(scroll, LayoutHelper.createLinear(LayoutHelper.MATCH_PARENT, LayoutHelper.WRAP_CONTENT));
        layout.addView(createStyles(), LayoutHelper.createLinear(LayoutHelper.MATCH_PARENT, 32, 0f, Gravity.TOP, 0, 10, 0, 0));
        LinearLayout colors = new LinearLayout(context);
        colors.setGravity(Gravity.CENTER);
        for (int i = 0; i < BACKGROUNDS.length; i++) {
            int index = i;
            View color = new View(context);
            int[] palette = BACKGROUNDS[i] != null ? BACKGROUNDS[i] : new int[]{Theme.getColor(Theme.key_chat_wallpaper, resourcesProvider), Theme.getColor(Theme.key_chat_wallpaper, resourcesProvider)};
            GradientDrawable circle = new GradientDrawable(GradientDrawable.Orientation.TL_BR, palette);
            circle.setShape(GradientDrawable.OVAL);
            circle.setStroke(dp(1), Theme.getColor(Theme.key_divider, resourcesProvider));
            color.setBackground(circle);
            color.setScaleX(i == background ? 1f : 0.75f);
            color.setScaleY(i == background ? 1f : 0.75f);
            color.setOnClickListener(view -> {
                background = index;
                for (int j = 0; j < colors.getChildCount(); j++) {
                    float scale = j == index ? 1f : 0.75f;
                    colors.getChildAt(j).animate().scaleX(scale).scaleY(scale).setDuration(150).start();
                }
                picture.invalidate();
            });
            colors.addView(color, LayoutHelper.createLinear(32, 32, 0f, Gravity.CENTER, 6, 10, 6, 6));
        }
        layout.addView(colors, LayoutHelper.createLinear(LayoutHelper.MATCH_PARENT, LayoutHelper.WRAP_CONTENT));
        if (group) {
            TextCheckCell names = new TextCheckCell(context, resourcesProvider);
            names.setTextAndCheck(getString(R.string.YoruShotHideNames), false, false);
            names.setBackground(Theme.getSelectorDrawable(false));
            names.setOnClickListener(view -> {
                anonymous = !anonymous;
                names.setChecked(anonymous);
                fill();
            });
            layout.addView(names, LayoutHelper.createLinear(LayoutHelper.MATCH_PARENT, LayoutHelper.WRAP_CONTENT));
        }
        FrameLayout buttons = new FrameLayout(context);
        ButtonWithCounterView save = new ButtonWithCounterView(context, false, resourcesProvider);
        save.setText(getString(R.string.YoruShotSave), false);
        save.setOnClickListener(view -> save());
        ButtonWithCounterView share = new ButtonWithCounterView(context, true, resourcesProvider);
        share.setText(getString(R.string.ShareFile), false);
        share.setOnClickListener(view -> share());
        LinearLayout row = new LinearLayout(context);
        row.addView(save, LayoutHelper.createLinear(0, 48, 1f, Gravity.CENTER, 0, 0, 4, 0));
        row.addView(share, LayoutHelper.createLinear(0, 48, 1f, Gravity.CENTER, 4, 0, 0, 0));
        buttons.addView(row, LayoutHelper.createFrame(LayoutHelper.MATCH_PARENT, 48, Gravity.CENTER, 14, 10, 14, 10));
        layout.addView(buttons, LayoutHelper.createLinear(LayoutHelper.MATCH_PARENT, LayoutHelper.WRAP_CONTENT));
        setCustomView(layout);
    }

    private static class Column extends LinearLayout {

        Column(Context context) {
            super(context);
            setOrientation(VERTICAL);
        }

        @Override
        protected boolean drawChild(Canvas canvas, View child, long drawingTime) {
            boolean result = super.drawChild(canvas, child, drawingTime);
            if (child instanceof ChatMessageCell cell && !cell.drawPinnedBottom()) {
                ImageReceiver avatar = cell.getAvatarImage();
                if (avatar != null) {
                    avatar.setVisible(true, false);
                    avatar.setImageY(child.getY() + child.getPaddingTop() + cell.getLayoutHeight() - dp(44));
                    avatar.draw(canvas);
                }
            }
            return result;
        }
    }

    private LinearLayout createCard() {
        Column card = new Column(getContext());
        GradientDrawable shape = new GradientDrawable();
        shape.setColor(Theme.multAlpha(Theme.getColor(Theme.key_windowBackgroundWhite, resourcesProvider) | 0xFF000000, 0.78f));
        shape.setCornerRadius(dp(16));
        card.setBackground(shape);
        card.setPadding(0, dp(8), 0, dp(8));
        picture.addView(card, LayoutHelper.createLinear(LayoutHelper.MATCH_PARENT, LayoutHelper.WRAP_CONTENT, 0f, Gravity.TOP, 0, picture.getChildCount() == 0 ? 0 : 12, 0, 0));
        return card;
    }

    private void addWindowButtons(LinearLayout card) {
        LinearLayout row = new LinearLayout(getContext());
        for (int color : new int[]{0xFFFF5F56, 0xFFFFBD2E, 0xFF27C93F}) {
            View dot = new View(getContext());
            GradientDrawable shape = new GradientDrawable();
            shape.setShape(GradientDrawable.OVAL);
            shape.setColor(color);
            dot.setBackground(shape);
            row.addView(dot, LayoutHelper.createLinear(10, 10, 0f, Gravity.CENTER_VERTICAL, 0, 0, 7, 0));
        }
        card.addView(row, LayoutHelper.createLinear(LayoutHelper.MATCH_PARENT, 18, 0f, Gravity.TOP, 14, 0, 14, 6));
    }

    private View createStyles() {
        LinearLayout row = new LinearLayout(getContext());
        row.setGravity(Gravity.CENTER);
        int[] titles = {R.string.YoruShotClassic, R.string.YoruShotCards, R.string.YoruShotCode};
        TextView[] views = new TextView[titles.length];
        Runnable update = () -> {
            for (int i = 0; i < views.length; i++) {
                int color = Theme.getColor(i == style ? Theme.key_featuredStickers_addButton : Theme.key_windowBackgroundWhiteGrayText, resourcesProvider);
                views[i].setTextColor(color);
                views[i].setBackground(Theme.createSimpleSelectorRoundRectDrawable(dp(16), i == style ? Theme.multAlpha(color, 0.12f) : 0, Theme.multAlpha(color, 0.12f)));
            }
        };
        for (int i = 0; i < titles.length; i++) {
            int index = i;
            TextView view = new TextView(getContext());
            view.setText(getString(titles[i]));
            view.setTextSize(TypedValue.COMPLEX_UNIT_DIP, 14);
            view.setTypeface(AndroidUtilities.bold());
            view.setGravity(Gravity.CENTER);
            view.setPadding(dp(12), 0, dp(12), 0);
            view.setOnClickListener(ignored -> {
                if (style != index) {
                    style = index;
                    update.run();
                    fill();
                }
            });
            views[i] = view;
            row.addView(view, LayoutHelper.createLinear(LayoutHelper.WRAP_CONTENT, 32, 0f, Gravity.CENTER, 3, 0, 3, 0));
        }
        update.run();
        return row;
    }

    private void fill() {
        for (ChatMessageCell cell : cells) {
            if (cell.getParent() instanceof ViewGroup parent) {
                parent.removeView(cell);
            }
        }
        picture.removeAllViews();
        int side = style == STYLE_CLASSIC ? 0 : dp(16);
        picture.setPadding(side, style == STYLE_CLASSIC ? dp(8) : dp(20), side, style == STYLE_CLASSIC ? dp(8) : dp(20));
        LinearLayout target = style == STYLE_CODE ? createCard() : picture;
        if (style == STYLE_CODE) {
            addWindowButtons(target);
        }
        cells.clear();
        for (int i = 0; i < messages.size(); i++) {
            MessageObject message = messages.get(i);
            boolean withPrevious = i > 0 && sameAuthor(messages.get(i - 1), message);
            boolean withNext = i + 1 < messages.size() && sameAuthor(message, messages.get(i + 1));
            ChatMessageCell cell = new ChatMessageCell(getContext(), currentAccount, false, null, resourcesProvider);
            cell.setDelegate(new ChatMessageCell.ChatMessageCellDelegate() {
            });
            cell.isChat = group && !anonymous;
            cell.isMegagroup = group;
            cell.setFullyDraw(true);
            cell.setMessageObject(message, null, withNext, withPrevious, false);
            cells.add(cell);
            if (style == STYLE_CARDS && !withPrevious) {
                target = createCard();
            }
            target.addView(cell, LayoutHelper.createLinear(LayoutHelper.MATCH_PARENT, LayoutHelper.WRAP_CONTENT));
        }
        picture.requestLayout();
        picture.invalidate();
    }

    private static boolean sameAuthor(MessageObject first, MessageObject second) {
        return first.getFromChatId() == second.getFromChatId() && first.isOutOwner() == second.isOutOwner() && Math.abs(second.messageOwner.date - first.messageOwner.date) <= 5 * 60;
    }

    private void render(Consumer<File> done) {
        if (working || picture.getWidth() == 0 || picture.getHeight() == 0) {
            return;
        }
        working = true;
        Bitmap bitmap;
        try {
            float scale = (float) Math.min(1.0, Math.sqrt((double) MAX_PIXELS / ((long) picture.getWidth() * picture.getHeight())));
            bitmap = Bitmap.createBitmap(Math.max(1, (int) (picture.getWidth() * scale)), Math.max(1, (int) (picture.getHeight() * scale)), Bitmap.Config.ARGB_8888);
            Canvas canvas = new Canvas(bitmap);
            canvas.scale(scale, scale);
            picture.draw(canvas);
        } catch (Throwable e) {
            FileLog.e(e);
            working = false;
            BulletinFactory.of(container, resourcesProvider).createErrorBulletin(getString(R.string.YoruShotFailed)).show();
            return;
        }
        Utilities.globalQueue.postRunnable(() -> {
            File file = new File(FileLoader.getDirectory(FileLoader.MEDIA_DIR_CACHE), "yoru_" + System.currentTimeMillis() + ".png");
            boolean success;
            try (FileOutputStream stream = new FileOutputStream(file)) {
                success = bitmap.compress(Bitmap.CompressFormat.PNG, 100, stream);
            } catch (Exception e) {
                FileLog.e(e);
                success = false;
            }
            bitmap.recycle();
            boolean ready = success;
            AndroidUtilities.runOnUIThread(() -> {
                working = false;
                if (ready) {
                    done.accept(file);
                } else {
                    BulletinFactory.of(container, resourcesProvider).createErrorBulletin(getString(R.string.YoruShotFailed)).show();
                }
            });
        });
    }

    private void save() {
        render(file -> {
            MediaController.saveFile(file.getAbsolutePath(), fragment.getParentActivity(), 0, null, "image/png", uri -> BulletinFactory.createSaveToGalleryBulletin(fragment, false, resourcesProvider).show());
            dismiss();
        });
    }

    private void share() {
        render(file -> {
            Context context = fragment.getParentActivity();
            if (context == null) {
                return;
            }
            try {
                Uri uri = FileProvider.getUriForFile(context, ApplicationLoader.getApplicationId() + ".provider", file);
                Intent intent = new Intent(Intent.ACTION_SEND).setType("image/png").putExtra(Intent.EXTRA_STREAM, uri).addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION);
                context.startActivity(Intent.createChooser(intent, LocaleController.getString(R.string.ShareFile)));
                dismiss();
            } catch (Exception e) {
                FileLog.e(e);
            }
        });
    }
}
