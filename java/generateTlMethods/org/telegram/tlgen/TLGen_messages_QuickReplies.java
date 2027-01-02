// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

public abstract class TLGen_messages_QuickReplies extends TLObject {
    public static TLGen_messages_QuickReplies TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        return TLdeserialize("messages.QuickReplies", fromConstructor(constructor), stream, constructor, exception);
    }

    private static TLGen_messages_QuickReplies fromConstructor(int constructor) {
        switch (constructor) {
            case TLGen_messages_QuickReplies_quickReplies.constructor:
                return new TLGen_messages_QuickReplies_quickReplies();
            case TLGen_messages_QuickReplies_quickRepliesNotModified.constructor:
                return new TLGen_messages_QuickReplies_quickRepliesNotModified();
        }
        return null;
    }
}
