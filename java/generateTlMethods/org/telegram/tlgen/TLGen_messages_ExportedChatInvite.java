// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

public abstract class TLGen_messages_ExportedChatInvite extends TLObject {
    public static TLGen_messages_ExportedChatInvite TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        return TLdeserialize("messages.ExportedChatInvite", fromConstructor(constructor), stream, constructor, exception);
    }

    private static TLGen_messages_ExportedChatInvite fromConstructor(int constructor) {
        switch (constructor) {
            case TLGen_messages_ExportedChatInvite_exportedChatInvite.constructor:
                return new TLGen_messages_ExportedChatInvite_exportedChatInvite();
            case TLGen_messages_ExportedChatInvite_exportedChatInviteReplaced.constructor:
                return new TLGen_messages_ExportedChatInvite_exportedChatInviteReplaced();
        }
        return null;
    }
}
