// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.OutputSerializedData;

public final class TLGen_messages_FavedStickers_favedStickersNotModified extends TLGen_messages_FavedStickers {
    public static final int constructor = 0x9e8fa6d3;

    @Override
    public String getName() {
        return "messages.favedStickersNotModified";
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
    }
}
