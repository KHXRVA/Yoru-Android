// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;

public final class TLMethod_stickers_setStickerSetThumb extends TLMethod<TLRPC.TL_messages_stickerSet> {
    public static final int constructor = 0xa76a5392;

    private int flags;
    public TLGen_InputStickerSet stickerset;
    public TLGen_InputDocument thumb;
    public long thumb_document_id;

    @Override
    public String getName() {
        return "stickers.setStickerSetThumb";
    }

    @Override
    public TLRPC.TL_messages_stickerSet deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLRPC.TL_messages_stickerSet.TLdeserialize(stream, constructor, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_0, thumb != null);
        stream.writeInt32(flags);
        stickerset.serializeToStream(stream);
        if (hasFlag(flags, FLAG_0)) {
            thumb.serializeToStream(stream);
        }
        if (hasFlag(flags, FLAG_1)) {
            stream.writeInt64(thumb_document_id);
        }
    }
}
