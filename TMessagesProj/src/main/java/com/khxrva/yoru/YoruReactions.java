package com.khxrva.yoru;

import static org.telegram.messenger.LocaleController.formatString;
import static org.telegram.messenger.LocaleController.getString;

import org.telegram.messenger.AndroidUtilities;
import org.telegram.messenger.MessagesController;
import org.telegram.messenger.R;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.*;
import org.telegram.ui.ActionBar.AlertDialog;
import org.telegram.ui.ActionBar.BaseFragment;
import org.telegram.ui.Components.BulletinFactory;

import java.util.ArrayList;

public final class YoruReactions {

    private final BaseFragment fragment;
    private final int account;
    private final long dialogId;
    private final ArrayList<Integer> found = new ArrayList<>();
    private int removed;
    private long lastProgress;

    private YoruReactions(BaseFragment fragment, long dialogId) {
        this.fragment = fragment;
        this.account = fragment.getCurrentAccount();
        this.dialogId = dialogId;
    }

    public static void confirm(BaseFragment fragment, long dialogId) {
        if (fragment.getParentActivity() == null) {
            return;
        }
        AlertDialog dialog = new AlertDialog.Builder(fragment.getParentActivity(), fragment.getResourceProvider())
                .setTitle(getString(R.string.YoruRemoveReactions))
                .setMessage(getString(R.string.YoruRemoveReactionsSure))
                .setPositiveButton(getString(R.string.Remove), (ignored, which) -> new YoruReactions(fragment, dialogId).search(0))
                .setNegativeButton(getString(R.string.Cancel), null)
                .create();
        fragment.showDialog(dialog);
        dialog.redPositive();
    }

    private static int floodSeconds(TLRPC.TL_error error) {
        if (error == null || error.text == null || !error.text.startsWith("FLOOD_")) {
            return 0;
        }
        return Math.max(1, Utilities.parseInt(error.text));
    }

    private void toast(String text) {
        if (!fragment.isFinished && fragment.getFragmentView() != null && !fragment.isPaused()) {
            BulletinFactory.of(fragment).createSimpleBulletin(R.raw.chats_infotip, text).show();
        }
    }

    private void search(int offsetId) {
        TLMethod_messages_getHistory request = new TLMethod_messages_getHistory();
        request.peer = MessagesController.getInstance(account).getInputPeer(dialogId);
        request.offset_id = offsetId;
        request.limit = 100;
        ConnectionsManager.getInstance(account).sendRequest(request, (response, error) -> AndroidUtilities.runOnUIThread(() -> {
            int wait = floodSeconds(error);
            if (wait > 0) {
                AndroidUtilities.runOnUIThread(() -> search(offsetId), wait * 1000L);
                return;
            }
            int count = 0;
            int minId = 0;
            if (response instanceof TLGen_messages_Messages result) {
                count = result.messages.size();
                for (TLRPC.Message message : result.messages) {
                    minId = minId == 0 ? message.id : Math.min(minId, message.id);
                    for (int i = 0; message.reactions != null && i < message.reactions.results.size(); i++) {
                        if (message.reactions.results.get(i).chosen) {
                            found.add(message.id);
                            break;
                        }
                    }
                }
            }
            int next = minId;
            if (count >= 100 && next > 1) {
                AndroidUtilities.runOnUIThread(() -> search(next), 200 + Utilities.random.nextInt(200));
            } else {
                remove();
            }
        }));
    }

    private void remove() {
        if (removed >= found.size()) {
            toast(formatString(R.string.YoruRemoveReactionsDone, found.size()));
            return;
        }
        TLMethod_messages_sendReaction request = new TLMethod_messages_sendReaction();
        request.peer = MessagesController.getInstance(account).getInputPeer(dialogId);
        request.msg_id = found.get(removed);
        ConnectionsManager.getInstance(account).sendRequest(request, (response, error) -> AndroidUtilities.runOnUIThread(() -> {
            int wait = floodSeconds(error);
            if (wait > 0) {
                AndroidUtilities.runOnUIThread(this::remove, wait * 1000L);
                return;
            }
            if (response instanceof TLGen_Updates updates) {
                Utilities.stageQueue.postRunnable(() -> MessagesController.getInstance(account).processUpdates(updates, false));
            }
            removed++;
            long now = System.currentTimeMillis();
            if (now - lastProgress > 4000 && removed < found.size()) {
                lastProgress = now;
                toast(formatString(R.string.YoruRemoveReactionsProgress, removed, found.size()));
            }
            AndroidUtilities.runOnUIThread(this::remove, 350 + Utilities.random.nextInt(300));
        }));
    }
}
