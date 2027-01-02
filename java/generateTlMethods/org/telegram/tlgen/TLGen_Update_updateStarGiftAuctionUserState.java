// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

public final class TLGen_Update_updateStarGiftAuctionUserState extends TLGen_Update {
    public static final int constructor = 0xdc58f31e;

    public long gift_id;
    public TLGen_StarGiftAuctionUserState user_state;

    @Override
    public String getName() {
        return "updateStarGiftAuctionUserState";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        gift_id = stream.readInt64(exception);
        user_state = TLGen_StarGiftAuctionUserState.TLdeserialize(stream, stream.readInt32(exception), exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeInt64(gift_id);
        user_state.serializeToStream(stream);
    }
}
