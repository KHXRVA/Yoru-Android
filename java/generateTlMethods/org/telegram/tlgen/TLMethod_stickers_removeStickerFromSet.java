// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;

public final class TLMethod_stickers_removeStickerFromSet extends TLMethod<TLRPC.TL_messages_stickerSet> {
    public static final int constructor = 0xf7760f51;

    public TLGen_InputDocument sticker;

    @Override
    public String getName() {
        return "stickers.removeStickerFromSet";
    }

    @Override
    public TLRPC.TL_messages_stickerSet deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLRPC.TL_messages_stickerSet.TLdeserialize(stream, constructor, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        sticker.serializeToStream(stream);
    }
}
