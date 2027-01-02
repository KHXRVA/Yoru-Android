// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

import java.util.ArrayList;

public abstract class TLGen_messages_BotResults extends TLObject {
    public int flags;
    public boolean gallery;
    public long query_id;
    public String next_offset;
    public TLGen_InlineBotSwitchPM switch_pm;
    public TLGen_InlineBotWebView switch_webview;
    public ArrayList<TLGen_BotInlineResult> results = new ArrayList<>();
    public int cache_time;
    public ArrayList<TLGen_User> users = new ArrayList<>();

    public static TLGen_messages_BotResults TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        return TLdeserialize("messages.BotResults", fromConstructor(constructor), stream, constructor, exception);
    }

    private static TLGen_messages_BotResults fromConstructor(int constructor) {
        switch (constructor) {
            case TLGen_messages_BotResults_botResults.constructor:
                return new TLGen_messages_BotResults_botResults();
            case TLGen_messages_BotResults_botResults_layer153.constructor:
                return new TLGen_messages_BotResults_botResults_layer153();
            case TLRPC.TL_messages_botResults_layer71.constructor:
                return new TLRPC.TL_messages_botResults_layer71();
        }
        return null;
    }
}
