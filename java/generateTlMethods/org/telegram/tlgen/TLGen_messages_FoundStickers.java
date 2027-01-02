// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

public abstract class TLGen_messages_FoundStickers extends TLObject {
    public static TLGen_messages_FoundStickers TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        return TLdeserialize("messages.FoundStickers", fromConstructor(constructor), stream, constructor, exception);
    }

    private static TLGen_messages_FoundStickers fromConstructor(int constructor) {
        switch (constructor) {
            case TLGen_messages_FoundStickers_foundStickers.constructor:
                return new TLGen_messages_FoundStickers_foundStickers();
            case TLGen_messages_FoundStickers_foundStickersNotModified.constructor:
                return new TLGen_messages_FoundStickers_foundStickersNotModified();
        }
        return null;
    }
}
