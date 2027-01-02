// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

public abstract class TLGen_messages_ChatInviteJoinResult extends TLObject {
    public static TLGen_messages_ChatInviteJoinResult TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        return TLdeserialize("messages.ChatInviteJoinResult", fromConstructor(constructor), stream, constructor, exception);
    }

    private static TLGen_messages_ChatInviteJoinResult fromConstructor(int constructor) {
        switch (constructor) {
            case TLGen_messages_ChatInviteJoinResult_chatInviteJoinResultOk.constructor:
                return new TLGen_messages_ChatInviteJoinResult_chatInviteJoinResultOk();
            case TLGen_messages_ChatInviteJoinResult_chatInviteJoinResultWebView.constructor:
                return new TLGen_messages_ChatInviteJoinResult_chatInviteJoinResultWebView();
        }
        return null;
    }
}
