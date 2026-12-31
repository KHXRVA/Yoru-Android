package com.khxrva.yoru;

import static org.telegram.messenger.LocaleController.formatString;
import static org.telegram.messenger.LocaleController.getString;

import com.radolyn.ayugram.messages.AyuMessagesController;

import org.telegram.messenger.AndroidUtilities;
import org.telegram.messenger.ChatObject;
import org.telegram.messenger.MessageObject;
import org.telegram.messenger.MessagesController;
import org.telegram.messenger.MessagesStorage;
import org.telegram.messenger.R;
import org.telegram.messenger.UserConfig;
import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.*;
import org.telegram.ui.ActionBar.AlertDialog;
import org.telegram.ui.ActionBar.BaseFragment;
import org.telegram.ui.Components.BulletinFactory;

import java.io.File;

import xyz.nextalone.nagram.NaConfig;

public final class YoruDeletedMedia {

    private static final int[] KEEP_DAYS = {0, 7, 30, 90, 180, 365};
    private static final long CLEANUP_INTERVAL = 60 * 60 * 1000L;
    private static long lastCleanup;

    private YoruDeletedMedia() {
    }

    public static boolean isKindAllowed(TLRPC.Message message) {
        NaConfig config = NaConfig.INSTANCE;
        TLRPC.MessageMedia media = message.media;
        if (media instanceof TLRPC.TL_messageMediaPhoto) {
            return config.getSaveDeletedPhotos().Bool();
        }
        if (!(media instanceof TLRPC.TL_messageMediaDocument) || media.document == null) {
            return true;
        }
        TLRPC.Document document = media.document;
        if (MessageObject.isVoiceDocument(document)) {
            return config.getSaveDeletedVoices().Bool();
        } else if (MessageObject.isRoundVideoDocument(document)) {
            return config.getSaveDeletedRounds().Bool();
        } else if (MessageObject.isStickerDocument(document) || MessageObject.isAnimatedStickerDocument(document, true) || MessageObject.isVideoStickerDocument(document)) {
            return config.getSaveDeletedStickers().Bool();
        } else if (MessageObject.isGifDocument(document)) {
            return config.getSaveDeletedGifs().Bool();
        } else if (MessageObject.isVideoDocument(document)) {
            return config.getSaveDeletedVideos().Bool();
        }
        return config.getSaveDeletedFiles().Bool();
    }

    public static synchronized void removeOld(File folder, File keepFile) {
        int index = NaConfig.INSTANCE.getKeepDeletedMedia().Int();
        long now = System.currentTimeMillis();
        if (index <= 0 || index >= KEEP_DAYS.length || Math.abs(now - lastCleanup) < CLEANUP_INTERVAL) {
            return;
        }
        lastCleanup = now;
        long oldest = now - KEEP_DAYS[index] * 24L * 60 * 60 * 1000;
        File[] files = folder.listFiles(file -> file.isFile() && !".nomedia".equals(file.getName()));
        if (files == null) {
            return;
        }
        for (File file : files) {
            long modified = file.lastModified();
            if (modified > 0 && modified < oldest && !file.equals(keepFile)) {
                file.delete();
            }
        }
    }

    public static void confirmClearChannels(BaseFragment fragment) {
        if (fragment.getParentActivity() == null) {
            return;
        }
        AlertDialog dialog = new AlertDialog.Builder(fragment.getParentActivity(), fragment.getResourceProvider())
                .setTitle(getString(R.string.ClearDeletedInChannels))
                .setMessage(getString(R.string.ClearDeletedInChannelsText))
                .setPositiveButton(getString(R.string.Clear), (ignored, which) -> clearChannels(fragment))
                .setNegativeButton(getString(R.string.Cancel), null)
                .create();
        fragment.showDialog(dialog);
        dialog.redPositive();
    }

    private static void clearChannels(BaseFragment fragment) {
        int account = fragment.getCurrentAccount();
        AyuMessagesController controller = AyuMessagesController.getInstance();
        controller.executeAsync(() -> {
            int cleared = 0;
            for (long dialogId : controller.getDialogsWithDeleted(UserConfig.getInstance(account).getClientUserId())) {
                if (dialogId >= 0) {
                    continue;
                }
                TLGen_Chat chat = MessagesController.getInstance(account).getChat(-dialogId);
                if (chat == null) {
                    chat = MessagesStorage.getInstance(account).getChatSync(-dialogId);
                }
                if (ChatObject.isChannelAndNotMegaGroup(chat)) {
                    controller.deleteCurrent(account, dialogId, 0, 0, null);
                    cleared++;
                }
            }
            int count = cleared;
            AndroidUtilities.runOnUIThread(() -> {
                if (!fragment.isFinished && fragment.getFragmentView() != null) {
                    BulletinFactory.of(fragment).createSimpleBulletin(R.raw.ic_delete, formatString(R.string.ClearDeletedInChannelsDone, count)).show();
                }
            });
        }, "yoruClearChannels");
    }
}
