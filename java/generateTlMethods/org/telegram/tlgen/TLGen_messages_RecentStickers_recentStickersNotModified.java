// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.OutputSerializedData;

public final class TLGen_messages_RecentStickers_recentStickersNotModified extends TLGen_messages_RecentStickers {
    public static final int constructor = 0xb17f890;

    @Override
    public String getName() {
        return "messages.recentStickersNotModified";
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
    }
}
