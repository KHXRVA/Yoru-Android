// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.OutputSerializedData;

public final class TLGen_messages_AllStickers_allStickersNotModified extends TLGen_messages_AllStickers {
    public static final int constructor = 0xe86602c3;

    @Override
    public String getName() {
        return "messages.allStickersNotModified";
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
    }
}
