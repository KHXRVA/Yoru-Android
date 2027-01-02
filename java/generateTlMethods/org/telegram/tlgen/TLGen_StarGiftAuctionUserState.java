// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

public final class TLGen_StarGiftAuctionUserState extends TLObject {
    public static final int constructor = 0x2eeed1c4;

    private int flags;
    public boolean returned;
    public long bid_amount;
    public int bid_date;
    public long min_bid_amount;
    public TLGen_Peer peer;
    public int acquired_count;

    public static TLGen_StarGiftAuctionUserState TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        final TLGen_StarGiftAuctionUserState result = TLGen_StarGiftAuctionUserState.constructor != constructor ? null : new TLGen_StarGiftAuctionUserState();
        return TLdeserialize("starGiftAuctionUserState", result, stream, constructor, exception);
    }

    @Override
    public String getName() {
        return "starGiftAuctionUserState";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        flags = stream.readInt32(exception);
        returned = hasFlag(flags, FLAG_1);
        if (hasFlag(flags, FLAG_0)) {
            bid_amount = stream.readInt64(exception);
            bid_date = stream.readInt32(exception);
            min_bid_amount = stream.readInt64(exception);
            peer = TLGen_Peer.TLdeserialize(stream, stream.readInt32(exception), exception);
        }
        acquired_count = stream.readInt32(exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_1, returned);
        stream.writeInt32(flags);
        if (hasFlag(flags, FLAG_0)) {
            stream.writeInt64(bid_amount);
            stream.writeInt32(bid_date);
            stream.writeInt64(min_bid_amount);
            peer.serializeToStream(stream);
        }
        stream.writeInt32(acquired_count);
    }
}
