// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;

public final class TLMethod_payments_getStarGiftAuctionState extends TLMethod<TLGen_payments_StarGiftAuctionState> {
    public static final int constructor = 0x5c9ff4d6;

    public TLGen_InputStarGiftAuction auction;
    public int version;

    @Override
    public String getName() {
        return "payments.getStarGiftAuctionState";
    }

    @Override
    public TLGen_payments_StarGiftAuctionState deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLGen_payments_StarGiftAuctionState.TLdeserialize(stream, constructor, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        auction.serializeToStream(stream);
        stream.writeInt32(version);
    }
}
