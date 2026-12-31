package com.khxrva.yoru.remote;

import android.os.SystemClock;

import org.telegram.messenger.AndroidUtilities;
import org.telegram.messenger.ApplicationLoader;
import org.telegram.messenger.MessagesController;
import org.telegram.messenger.UserConfig;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.*;

import java.util.ArrayList;
import java.util.List;

public final class YoruRemoteLoader {

    private static final long INTERVAL = 60 * 60_000;
    private static final long RETRY_INTERVAL = 5 * 60_000;

    private static boolean started;
    private static long nextRequest;
    private static int generation;

    private YoruRemoteLoader() {
    }

    public static void start() {
        AndroidUtilities.runOnUIThread(() -> {
            if (!started) {
                started = true;
                tick();
            }
        });
    }

    private static void tick() {
        boolean active = !ApplicationLoader.mainInterfacePaused;
        AndroidUtilities.runOnUIThread(YoruRemoteLoader::tick, active ? 10_000 : 60_000);
        YoruRemote.refresh();
        long clock = SystemClock.elapsedRealtime();
        int account = UserConfig.selectedAccount;
        if (!active || clock < nextRequest || !UserConfig.getInstance(account).isClientActivated()) {
            return;
        }
        nextRequest = clock + RETRY_INTERVAL;
        request(account, YoruRemote.bots(), 0, ++generation);
    }

    private static void request(int account, List<String> bots, int index, int number) {
        if (index >= bots.size() || number != generation) {
            return;
        }
        Runnable next = () -> request(account, bots, index + 1, number);
        MessagesController controller = MessagesController.getInstance(account);
        controller.getUserNameResolver().resolve(bots.get(index), id -> {
            TLGen_User user = id == null || id <= 0 ? null : controller.getUser(id);
            if (user == null || !user.bot) {
                next.run();
                return;
            }
            TLMethod_messages_getInlineBotResults req = new TLMethod_messages_getInlineBotResults();
            req.bot = controller.getInputUser(user);
            req.peer = controller.getInputPeer(user.id);
            req.query = YoruRemoteCodec.QUERY;
            req.offset = "";
            ConnectionsManager.getInstance(account).sendRequest(req, (response, error) -> {
                List<String> texts = new ArrayList<>();
                if (response instanceof TLGen_messages_BotResults) {
                    for (TLGen_BotInlineResult result : ((TLGen_messages_BotResults) response).results) {
                        if (result.send_message != null && result.send_message.message != null) {
                            texts.add(result.send_message.message);
                        }
                    }
                }
                AndroidUtilities.runOnUIThread(() -> {
                    if (number != generation) {
                        return;
                    }
                    YoruRemoteCodec.Answer answer = YoruRemoteCodec.open(texts, System.currentTimeMillis() / 1000, YoruRemote.certificate());
                    if (answer != null && YoruRemote.update(answer)) {
                        nextRequest = SystemClock.elapsedRealtime() + INTERVAL;
                    } else {
                        next.run();
                    }
                });
            }, ConnectionsManager.RequestFlagFailOnServerErrors);
        });
    }
}
