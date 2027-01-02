// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.OutputSerializedData;

public final class TLGen_InputStickerSet_inputStickerSetAnimatedEmoji extends TLGen_InputStickerSet {
    public static final int constructor = 0x28703c8;

    @Override
    public String getName() {
        return "inputStickerSetAnimatedEmoji";
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
    }
}
