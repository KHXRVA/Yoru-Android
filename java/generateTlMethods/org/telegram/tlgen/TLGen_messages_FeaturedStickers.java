// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

public abstract class TLGen_messages_FeaturedStickers extends TLObject {
    public static TLGen_messages_FeaturedStickers TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        return TLdeserialize("messages.FeaturedStickers", fromConstructor(constructor), stream, constructor, exception);
    }

    private static TLGen_messages_FeaturedStickers fromConstructor(int constructor) {
        switch (constructor) {
            case TLGen_messages_FeaturedStickers_featuredStickers.constructor:
                return new TLGen_messages_FeaturedStickers_featuredStickers();
            case TLGen_messages_FeaturedStickers_featuredStickersNotModified.constructor:
                return new TLGen_messages_FeaturedStickers_featuredStickersNotModified();
        }
        return null;
    }
}
