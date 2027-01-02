// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.OutputSerializedData;

public final class TLGen_InputStickerSet_inputStickerSetEmojiDefaultStatuses extends TLGen_InputStickerSet {
    public static final int constructor = 0x29d0f5ee;

    @Override
    public String getName() {
        return "inputStickerSetEmojiDefaultStatuses";
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
    }
}
