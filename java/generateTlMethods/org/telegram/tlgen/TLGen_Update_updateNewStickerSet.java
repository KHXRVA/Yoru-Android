// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLRPC;

public final class TLGen_Update_updateNewStickerSet extends TLGen_Update {
    public static final int constructor = 0x688a30aa;

    public TLRPC.TL_messages_stickerSet stickerset;

    @Override
    public String getName() {
        return "updateNewStickerSet";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        stickerset = TLRPC.TL_messages_stickerSet.TLdeserialize(stream, stream.readInt32(exception), exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stickerset.serializeToStream(stream);
    }
}
