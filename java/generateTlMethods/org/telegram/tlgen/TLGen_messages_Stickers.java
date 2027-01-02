// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

public abstract class TLGen_messages_Stickers extends TLObject {
    public static TLGen_messages_Stickers TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        return TLdeserialize("messages.Stickers", fromConstructor(constructor), stream, constructor, exception);
    }

    private static TLGen_messages_Stickers fromConstructor(int constructor) {
        switch (constructor) {
            case TLGen_messages_Stickers_stickers.constructor:
                return new TLGen_messages_Stickers_stickers();
            case TLGen_messages_Stickers_stickersNotModified.constructor:
                return new TLGen_messages_Stickers_stickersNotModified();
        }
        return null;
    }
}
