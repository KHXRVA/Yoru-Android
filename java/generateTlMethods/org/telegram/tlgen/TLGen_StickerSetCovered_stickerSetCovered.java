// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLRPC;

public final class TLGen_StickerSetCovered_stickerSetCovered extends TLGen_StickerSetCovered {
    public static final int constructor = 0x6410a5d2;

    @Override
    public String getName() {
        return "stickerSetCovered";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        set = TLRPC.StickerSet.TLdeserialize(stream, stream.readInt32(exception), exception);
        cover = TLRPC.Document.TLdeserialize(stream, stream.readInt32(exception), exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        set.serializeToStream(stream);
        cover.serializeToStream(stream);
    }
}
