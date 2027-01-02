// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.OutputSerializedData;

public final class TLGen_InputStickerSet_inputStickerSetEmojiGenericAnimations extends TLGen_InputStickerSet {
    public static final int constructor = 0x4c4d4ce;

    @Override
    public String getName() {
        return "inputStickerSetEmojiGenericAnimations";
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
    }
}
