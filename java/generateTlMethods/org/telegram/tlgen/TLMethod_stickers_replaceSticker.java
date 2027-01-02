// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;

public final class TLMethod_stickers_replaceSticker extends TLMethod<TLRPC.TL_messages_stickerSet> {
    public static final int constructor = 0x4696459a;

    public TLGen_InputDocument sticker;
    public TLRPC.TL_inputStickerSetItem new_sticker;

    @Override
    public String getName() {
        return "stickers.replaceSticker";
    }

    @Override
    public TLRPC.TL_messages_stickerSet deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLRPC.TL_messages_stickerSet.TLdeserialize(stream, constructor, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        sticker.serializeToStream(stream);
        new_sticker.serializeToStream(stream);
    }
}
