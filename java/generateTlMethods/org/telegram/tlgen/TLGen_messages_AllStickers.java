// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

public abstract class TLGen_messages_AllStickers extends TLObject {
    public static TLGen_messages_AllStickers TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        return TLdeserialize("messages.AllStickers", fromConstructor(constructor), stream, constructor, exception);
    }

    private static TLGen_messages_AllStickers fromConstructor(int constructor) {
        switch (constructor) {
            case TLGen_messages_AllStickers_allStickers.constructor:
                return new TLGen_messages_AllStickers_allStickers();
            case TLGen_messages_AllStickers_allStickersNotModified.constructor:
                return new TLGen_messages_AllStickers_allStickersNotModified();
        }
        return null;
    }
}
