// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

public abstract class TLGen_JoinChatBotResult extends TLObject {
    public static TLGen_JoinChatBotResult TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        return TLdeserialize("JoinChatBotResult", fromConstructor(constructor), stream, constructor, exception);
    }

    private static TLGen_JoinChatBotResult fromConstructor(int constructor) {
        switch (constructor) {
            case TLGen_JoinChatBotResult_joinChatBotResultApproved.constructor:
                return new TLGen_JoinChatBotResult_joinChatBotResultApproved();
            case TLGen_JoinChatBotResult_joinChatBotResultDeclined.constructor:
                return new TLGen_JoinChatBotResult_joinChatBotResultDeclined();
            case TLGen_JoinChatBotResult_joinChatBotResultQueued.constructor:
                return new TLGen_JoinChatBotResult_joinChatBotResultQueued();
            case TLGen_JoinChatBotResult_joinChatBotResultWebView.constructor:
                return new TLGen_JoinChatBotResult_joinChatBotResultWebView();
        }
        return null;
    }
}
