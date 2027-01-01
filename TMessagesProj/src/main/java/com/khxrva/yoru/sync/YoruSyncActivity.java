package com.khxrva.yoru.sync;

import static org.telegram.messenger.LocaleController.formatString;
import static org.telegram.messenger.LocaleController.getString;

import android.content.ClipData;
import android.content.ClipDescription;
import android.content.ClipboardManager;
import android.content.Context;
import android.os.Build;
import android.os.PersistableBundle;
import android.view.View;
import android.widget.FrameLayout;

import com.khxrva.yoru.remote.YoruRemote;

import org.telegram.messenger.LocaleController;
import org.telegram.messenger.NotificationCenter;
import org.telegram.messenger.R;
import org.telegram.ui.ActionBar.AlertDialog;
import org.telegram.ui.ActionBar.Theme;
import org.telegram.ui.CameraScanActivity;
import org.telegram.ui.ChatActivity;
import org.telegram.ui.Components.BulletinFactory;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.Components.LayoutHelper;
import org.telegram.ui.Components.QRCodeBottomSheet;
import org.telegram.ui.Components.UItem;
import org.telegram.ui.Components.UniversalAdapter;
import org.telegram.ui.Components.UniversalFragment;

import java.util.ArrayList;
import java.util.Objects;

public class YoruSyncActivity extends UniversalFragment implements NotificationCenter.NotificationCenterDelegate {

    private static final int BUTTON_CREATE = 1;
    private static final int BUTTON_SCAN = 2;
    private static final int BUTTON_ENTER = 3;
    private static final int CHECK_ON = 4;
    private static final int BUTTON_QR = 5;
    private static final int BUTTON_COPY = 6;
    private static final int BUTTON_SIZE = 7;
    private static final int BUTTON_NOW = 8;
    private static final int BUTTON_OFF = 9;
    private static final int BUTTON_CHANNEL = 10;
    private static final int DEVICE = 100;

    private static final int[] SIZES = {-1, 10, 50, 200, 0};

    private YoruSyncEngine engine;
    private boolean creating;
    private String linkKey;

    public YoruSyncActivity() {
        this(null);
    }

    public YoruSyncActivity(String linkKey) {
        this.linkKey = linkKey;
    }

    @Override
    public boolean onFragmentCreate() {
        engine = YoruSyncEngine.getInstance(currentAccount);
        if (engine.getStatus().key == null) {
            YoruSyncEngine.start(currentAccount);
        }
        getNotificationCenter().addObserver(this, YoruSyncEngine.DID_CHANGE);
        NotificationCenter.getGlobalInstance().addObserver(this, YoruRemote.DID_CHANGE);
        return super.onFragmentCreate();
    }

    @Override
    public void onBecomeFullyVisible() {
        super.onBecomeFullyVisible();
        String text = linkKey;
        linkKey = null;
        if (text != null) {
            openLink(text);
        }
    }

    @Override
    public void onFragmentDestroy() {
        getNotificationCenter().removeObserver(this, YoruSyncEngine.DID_CHANGE);
        NotificationCenter.getGlobalInstance().removeObserver(this, YoruRemote.DID_CHANGE);
        super.onFragmentDestroy();
    }

    @Override
    public void didReceivedNotification(int id, int account, Object... args) {
        if ((id == YoruSyncEngine.DID_CHANGE || id == YoruRemote.DID_CHANGE) && listView != null) {
            listView.adapter.update(true);
        }
    }

    @Override
    protected CharSequence getTitle() {
        return getString(R.string.YoruSync);
    }

    private static String sizeText(int megabytes) {
        return megabytes < 0 ? getString(R.string.YoruSyncMediaNone) : megabytes == 0 ? getString(R.string.YoruSyncMediaAll) : formatString(R.string.YoruSyncMediaLimit, megabytes);
    }

    @Override
    protected void fillItems(ArrayList<UItem> items, UniversalAdapter adapter) {
        YoruSyncEngine.Status status = engine.getStatus();
        String off = YoruRemote.offText(YoruRemote.Feature.SYNC);
        boolean enabled = off == null;
        if (status.key == null) {
            items.add(UItem.asShadow(enabled ? getString(R.string.YoruSyncAbout) : off));
            items.add(UItem.asHeader(getString(R.string.YoruSyncFirstDevice)));
            items.add(UItem.asButton(BUTTON_CREATE, R.drawable.msg_channel_create, getString(R.string.YoruSyncCreate)).setEnabled(enabled));
            items.add(UItem.asShadow(getString(R.string.YoruSyncCreateInfo)));
            items.add(UItem.asHeader(getString(R.string.YoruSyncOtherDevice)));
            items.add(UItem.asButton(BUTTON_SCAN, R.drawable.msg_qrcode, getString(R.string.YoruSyncScan)).setEnabled(enabled));
            items.add(UItem.asButton(BUTTON_ENTER, R.drawable.msg_link, getString(R.string.YoruSyncEnter)).setEnabled(enabled));
            items.add(UItem.asShadow(getString(R.string.YoruSyncOtherDeviceInfo)));
            return;
        }
        items.add(UItem.asCheck(CHECK_ON, getString(R.string.YoruSyncOn)).setChecked(status.on).setEnabled(enabled));
        items.add(UItem.asShadow(enabled ? statusText(status) : off));
        items.add(UItem.asHeader(getString(R.string.YoruSyncKey)));
        items.add(UItem.asButton(BUTTON_QR, R.drawable.msg_qrcode, getString(R.string.YoruSyncShowQr)));
        items.add(UItem.asButton(BUTTON_COPY, R.drawable.msg_copy, getString(R.string.YoruSyncCopy)));
        items.add(UItem.asShadow(getString(R.string.YoruSyncKeyInfo)));
        items.add(UItem.asButton(BUTTON_SIZE, getString(R.string.YoruSyncMedia), sizeText(status.megabytes)));
        items.add(UItem.asShadow(getString(R.string.YoruSyncMediaInfo)));
        if (status.on) {
            items.add(UItem.asHeader(getString(R.string.YoruSyncDevices)));
            for (int i = 0; i < status.devices.size(); i++) {
                YoruSyncState.Device device = status.devices.get(i);
                items.add(UItem.asButton(DEVICE + i, device.name, i == 0 ? getString(R.string.YoruSyncThisDevice) : LocaleController.formatDateTime(device.time, true)));
            }
            items.add(UItem.asShadow(null));
            items.add(UItem.asButton(BUTTON_NOW, R.drawable.msg_retry, getString(R.string.YoruSyncNow)).setEnabled(enabled));
        }
        items.add(UItem.asButton(BUTTON_CHANNEL, R.drawable.msg_channel, getString(R.string.YoruSyncOpenChannel)));
        items.add(UItem.asButton(BUTTON_OFF, R.drawable.msg_delete, getString(R.string.YoruSyncDisconnect)).red());
        items.add(UItem.asShadow(getString(R.string.YoruSyncDisconnectInfo)));
    }

    private static String statusText(YoruSyncEngine.Status status) {
        if (!status.on) {
            return getString(R.string.YoruSyncPaused);
        }
        if (status.problem == YoruSyncEngine.PROBLEM_CHANNEL) {
            return getString(R.string.YoruSyncNoChannel);
        }
        if (status.problem == YoruSyncEngine.PROBLEM_UNREADABLE) {
            return getString(R.string.YoruSyncUnreadable);
        }
        String text = formatString(R.string.YoruSyncReceived, status.received);
        if (status.waiting > 0) {
            text += "\n" + formatString(R.string.YoruSyncWaiting, status.waiting);
        }
        return status.lastSync == 0 ? text : text + "\n" + formatString(R.string.YoruSyncLast, LocaleController.formatDateTime(status.lastSync, true));
    }

    @Override
    protected void onClick(UItem item, View view, int position, float x, float y) {
        if (!item.enabled) {
            return;
        }
        switch (item.id) {
            case BUTTON_CREATE:
                warn(this::create);
                break;
            case BUTTON_SCAN:
                warn(this::scan);
                break;
            case BUTTON_ENTER:
                warn(this::enter);
                break;
            case CHECK_ON:
                engine.setOn(!engine.getStatus().on);
                break;
            case BUTTON_QR:
                showQr();
                break;
            case BUTTON_COPY:
                copyKey();
                break;
            case BUTTON_SIZE:
                chooseSize();
                break;
            case BUTTON_NOW:
                engine.syncNow();
                BulletinFactory.of(this).createSimpleBulletin(R.raw.contact_check, getString(R.string.YoruSyncNowDone)).show();
                break;
            case BUTTON_CHANNEL:
                openChannel();
                break;
            case BUTTON_OFF:
                confirmDisconnect();
                break;
        }
    }

    @Override
    protected boolean onLongClick(UItem item, View view, int position, float x, float y) {
        return false;
    }

    private void openLink(String text) {
        String off = YoruRemote.offText(YoruRemote.Feature.SYNC);
        if (off != null) {
            BulletinFactory.of(this).createErrorBulletin(off).show();
            return;
        }
        if (!engine.accepts(text)) {
            BulletinFactory.of(this).createErrorBulletin(getString(R.string.YoruSyncWrongKey)).show();
            return;
        }
        String saved = engine.savedKey();
        if (saved == null) {
            warn(getString(R.string.YoruSyncWarning) + "\n\n" + getString(R.string.YoruSyncLinkWarning), () -> connectLink(text, null));
        } else if (saved.equals(YoruSyncKey.parse(text).text())) {
            BulletinFactory.of(this).createSimpleBulletin(R.raw.contact_check, getString(R.string.YoruSyncSameKey)).show();
        } else {
            confirmReplace(text, saved);
        }
    }

    private void confirmReplace(String text, String saved) {
        if (getParentActivity() == null) {
            return;
        }
        AlertDialog dialog = new AlertDialog.Builder(getParentActivity(), resourceProvider)
                .setTitle(getString(R.string.YoruSyncReplaceTitle))
                .setMessage(getString(R.string.YoruSyncReplaceInfo) + "\n\n" + getString(R.string.YoruSyncLinkWarning))
                .setPositiveButton(getString(R.string.YoruSyncReplace), (ignored, which) -> connectLink(text, saved))
                .setNegativeButton(getString(R.string.Cancel), null)
                .create();
        showDialog(dialog);
        dialog.redPositive();
    }

    private void connectLink(String text, String replaced) {
        if (!Objects.equals(engine.savedKey(), replaced)) {
            openLink(text);
            return;
        }
        if (replaced != null) {
            engine.disconnect();
        }
        connect(text);
    }

    private void warn(Runnable next) {
        warn(getString(R.string.YoruSyncWarning), next);
    }

    private void warn(String message, Runnable next) {
        if (getParentActivity() == null) {
            return;
        }
        showDialog(new AlertDialog.Builder(getParentActivity(), resourceProvider)
                .setTitle(getString(R.string.YoruSyncWarningTitle))
                .setMessage(message)
                .setPositiveButton(getString(R.string.YoruSyncWarningAgree), (dialog, which) -> next.run())
                .setNegativeButton(getString(R.string.Cancel), null)
                .create());
    }

    private void create() {
        if (creating) {
            return;
        }
        creating = true;
        engine.createChannel(success -> {
            creating = false;
            if (isFinished) {
                return;
            }
            if (success) {
                BulletinFactory.of(this).createSimpleBulletin(R.raw.contact_check, getString(R.string.YoruSyncCreated)).show();
            } else {
                BulletinFactory.of(this).createErrorBulletin(getString(R.string.YoruSyncCreateFailed)).show();
            }
        });
    }

    private void connect(String text) {
        if (engine.connect(text)) {
            BulletinFactory.of(this).createSimpleBulletin(R.raw.contact_check, getString(R.string.YoruSyncConnected)).show();
        } else {
            BulletinFactory.of(this).createErrorBulletin(getString(R.string.YoruSyncWrongKey)).show();
        }
    }

    private void scan() {
        CameraScanActivity.showAsSheet(this, true, CameraScanActivity.TYPE_QR, new CameraScanActivity.CameraScanActivityDelegate() {
            @Override
            public void didFindQr(String text) {
                connect(text);
            }
        });
    }

    private void enter() {
        Context context = getParentActivity();
        if (context == null) {
            return;
        }
        EditTextBoldCursor field = new EditTextBoldCursor(context);
        field.setTextSize(16);
        field.setTextColor(Theme.getColor(Theme.key_dialogTextBlack, resourceProvider));
        field.setHintTextColor(Theme.getColor(Theme.key_dialogTextHint, resourceProvider));
        field.setHint("yoru-sync:1:\u2026");
        FrameLayout container = new FrameLayout(context);
        container.addView(field, LayoutHelper.createFrame(LayoutHelper.MATCH_PARENT, LayoutHelper.WRAP_CONTENT, 0, 22, 4, 22, 4));
        showDialog(new AlertDialog.Builder(context, resourceProvider)
                .setTitle(getString(R.string.YoruSyncEnter))
                .setView(container)
                .setPositiveButton(getString(R.string.OK), (dialog, which) -> connect(field.getText().toString()))
                .setNegativeButton(getString(R.string.Cancel), null)
                .create());
    }

    private void showQr() {
        String key = engine.getStatus().key;
        if (key != null && getParentActivity() != null) {
            showDialog(new QRCodeBottomSheet(getParentActivity(), getString(R.string.YoruSyncKey), key, getString(R.string.YoruSyncQrInfo), false, resourceProvider));
        }
    }

    private void copyKey() {
        String key = engine.getStatus().key;
        if (key == null || getParentActivity() == null) {
            return;
        }
        ClipData data = ClipData.newPlainText("label", key);
        if (Build.VERSION.SDK_INT >= 33) {
            PersistableBundle extras = new PersistableBundle();
            extras.putBoolean(ClipDescription.EXTRA_IS_SENSITIVE, true);
            data.getDescription().setExtras(extras);
        }
        ((ClipboardManager) getParentActivity().getSystemService(Context.CLIPBOARD_SERVICE)).setPrimaryClip(data);
        BulletinFactory.of(this).createCopyBulletin(getString(R.string.YoruSyncCopied)).show();
    }

    private void chooseSize() {
        if (getParentActivity() == null) {
            return;
        }
        CharSequence[] titles = new CharSequence[SIZES.length];
        for (int i = 0; i < SIZES.length; i++) {
            titles[i] = sizeText(SIZES[i]);
        }
        showDialog(new AlertDialog.Builder(getParentActivity(), resourceProvider)
                .setTitle(getString(R.string.YoruSyncMedia))
                .setItems(titles, (dialog, which) -> engine.setMegabytes(SIZES[which]))
                .setNegativeButton(getString(R.string.Cancel), null)
                .create());
    }

    private void openChannel() {
        long channelId = engine.getStatus().channelId;
        if (channelId == 0) {
            return;
        }
        if (getMessagesController().getChat(channelId) == null) {
            BulletinFactory.of(this).createErrorBulletin(getString(R.string.YoruSyncNoChannel)).show();
            return;
        }
        presentFragment(ChatActivity.of(-channelId));
    }

    private void confirmDisconnect() {
        if (getParentActivity() == null) {
            return;
        }
        AlertDialog dialog = new AlertDialog.Builder(getParentActivity(), resourceProvider)
                .setTitle(getString(R.string.YoruSyncDisconnect))
                .setMessage(getString(R.string.YoruSyncDisconnectSure))
                .setPositiveButton(getString(R.string.YoruSyncDisconnect), (ignored, which) -> engine.disconnect())
                .setNegativeButton(getString(R.string.Cancel), null)
                .create();
        showDialog(dialog);
        dialog.redPositive();
    }
}
