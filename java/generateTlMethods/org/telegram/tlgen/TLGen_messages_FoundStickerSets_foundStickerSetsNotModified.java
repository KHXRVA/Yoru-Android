// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.OutputSerializedData;

public final class TLGen_messages_FoundStickerSets_foundStickerSetsNotModified extends TLGen_messages_FoundStickerSets {
    public static final int constructor = 0xd54b65d;

    @Override
    public String getName() {
        return "messages.foundStickerSetsNotModified";
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
    }
}
