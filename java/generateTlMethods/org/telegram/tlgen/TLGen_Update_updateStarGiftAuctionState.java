// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

public final class TLGen_Update_updateStarGiftAuctionState extends TLGen_Update {
    public static final int constructor = 0x48e246c2;

    public long gift_id;
    public TLGen_StarGiftAuctionState state;

    @Override
    public String getName() {
        return "updateStarGiftAuctionState";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        gift_id = stream.readInt64(exception);
        state = TLGen_StarGiftAuctionState.TLdeserialize(stream, stream.readInt32(exception), exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeInt64(gift_id);
        state.serializeToStream(stream);
    }
}
