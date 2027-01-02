// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;

public final class TLMethod_stickers_changeSticker extends TLMethod<TLRPC.TL_messages_stickerSet> {
    public static final int constructor = 0xf5537ebc;

    private int flags;
    public TLGen_InputDocument sticker;
    public String emoji;
    public TLGen_MaskCoords mask_coords;
    public String keywords;

    @Override
    public String getName() {
        return "stickers.changeSticker";
    }

    @Override
    public TLRPC.TL_messages_stickerSet deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLRPC.TL_messages_stickerSet.TLdeserialize(stream, constructor, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_0, emoji != null);
        flags = setFlag(flags, FLAG_1, mask_coords != null);
        flags = setFlag(flags, FLAG_2, keywords != null);
        stream.writeInt32(flags);
        sticker.serializeToStream(stream);
        if (hasFlag(flags, FLAG_0)) {
            stream.writeString(emoji);
        }
        if (hasFlag(flags, FLAG_1)) {
            mask_coords.serializeToStream(stream);
        }
        if (hasFlag(flags, FLAG_2)) {
            stream.writeString(keywords);
        }
    }
}
