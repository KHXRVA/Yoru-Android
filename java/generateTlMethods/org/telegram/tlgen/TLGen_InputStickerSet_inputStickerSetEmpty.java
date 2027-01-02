// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.OutputSerializedData;

public final class TLGen_InputStickerSet_inputStickerSetEmpty extends TLGen_InputStickerSet {
    public static final int constructor = 0xffb62b95;

    @Override
    public String getName() {
        return "inputStickerSetEmpty";
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
    }
}
