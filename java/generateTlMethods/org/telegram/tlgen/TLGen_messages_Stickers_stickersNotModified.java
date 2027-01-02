// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.OutputSerializedData;

public final class TLGen_messages_Stickers_stickersNotModified extends TLGen_messages_Stickers {
    public static final int constructor = 0xf1749a22;

    @Override
    public String getName() {
        return "messages.stickersNotModified";
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
    }
}
