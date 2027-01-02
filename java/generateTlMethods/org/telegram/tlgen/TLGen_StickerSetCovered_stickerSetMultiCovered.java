// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;

public final class TLGen_StickerSetCovered_stickerSetMultiCovered extends TLGen_StickerSetCovered {
    public static final int constructor = 0x3407e51b;

    @Override
    public String getName() {
        return "stickerSetMultiCovered";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        set = TLRPC.StickerSet.TLdeserialize(stream, stream.readInt32(exception), exception);
        covers = Vector.deserialize(stream, TLRPC.Document::TLdeserialize, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        set.serializeToStream(stream);
        Vector.serialize(stream, covers);
    }
}
