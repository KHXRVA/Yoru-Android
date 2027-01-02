// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.tl.TL_stars;

public final class TLGen_StarGiftActiveAuctionState extends TLObject {
    public static final int constructor = 0xd31bc45d;

    public TL_stars.StarGift gift;
    public TLGen_StarGiftAuctionState state;
    public TLGen_StarGiftAuctionUserState user_state;

    public static TLGen_StarGiftActiveAuctionState TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        final TLGen_StarGiftActiveAuctionState result = TLGen_StarGiftActiveAuctionState.constructor != constructor ? null : new TLGen_StarGiftActiveAuctionState();
        return TLdeserialize("starGiftActiveAuctionState", result, stream, constructor, exception);
    }

    @Override
    public String getName() {
        return "starGiftActiveAuctionState";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        gift = TL_stars.StarGift.TLdeserialize(stream, stream.readInt32(exception), exception);
        state = TLGen_StarGiftAuctionState.TLdeserialize(stream, stream.readInt32(exception), exception);
        user_state = TLGen_StarGiftAuctionUserState.TLdeserialize(stream, stream.readInt32(exception), exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        gift.serializeToStream(stream);
        state.serializeToStream(stream);
        user_state.serializeToStream(stream);
    }
}
