// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

public abstract class TLGen_messages_RecentStickers extends TLObject {
    public static TLGen_messages_RecentStickers TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        return TLdeserialize("messages.RecentStickers", fromConstructor(constructor), stream, constructor, exception);
    }

    private static TLGen_messages_RecentStickers fromConstructor(int constructor) {
        switch (constructor) {
            case TLGen_messages_RecentStickers_recentStickers.constructor:
                return new TLGen_messages_RecentStickers_recentStickers();
            case TLGen_messages_RecentStickers_recentStickersNotModified.constructor:
                return new TLGen_messages_RecentStickers_recentStickersNotModified();
        }
        return null;
    }
}
