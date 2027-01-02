// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.OutputSerializedData;

public final class TLGen_InputStickerSet_inputStickerSetPremiumGifts extends TLGen_InputStickerSet {
    public static final int constructor = 0xc88b3b02;

    @Override
    public String getName() {
        return "inputStickerSetPremiumGifts";
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
    }
}
