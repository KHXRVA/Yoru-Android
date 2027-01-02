// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

public abstract class TLGen_messages_FavedStickers extends TLObject {
    public static TLGen_messages_FavedStickers TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        return TLdeserialize("messages.FavedStickers", fromConstructor(constructor), stream, constructor, exception);
    }

    private static TLGen_messages_FavedStickers fromConstructor(int constructor) {
        switch (constructor) {
            case TLGen_messages_FavedStickers_favedStickers.constructor:
                return new TLGen_messages_FavedStickers_favedStickers();
            case TLGen_messages_FavedStickers_favedStickersNotModified.constructor:
                return new TLGen_messages_FavedStickers_favedStickersNotModified();
        }
        return null;
    }
}
