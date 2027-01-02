// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.OutputSerializedData;

public final class TLGen_InputStickerSet_inputStickerSetEmojiChannelDefaultStatuses extends TLGen_InputStickerSet {
    public static final int constructor = 0x49748553;

    @Override
    public String getName() {
        return "inputStickerSetEmojiChannelDefaultStatuses";
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
    }
}
