// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

public final class TLGen_AuctionBidLevel extends TLObject {
    public static final int constructor = 0x310240cc;

    public int pos;
    public long amount;
    public int date;

    public static TLGen_AuctionBidLevel TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        final TLGen_AuctionBidLevel result = TLGen_AuctionBidLevel.constructor != constructor ? null : new TLGen_AuctionBidLevel();
        return TLdeserialize("auctionBidLevel", result, stream, constructor, exception);
    }

    @Override
    public String getName() {
        return "auctionBidLevel";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        pos = stream.readInt32(exception);
        amount = stream.readInt64(exception);
        date = stream.readInt32(exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeInt32(pos);
        stream.writeInt64(amount);
        stream.writeInt32(date);
    }
}
