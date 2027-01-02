// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

public final class TLGen_StarGiftAuctionAcquiredGift extends TLObject {
    public static final int constructor = 0x42b00348;

    private int flags;
    public boolean name_hidden;
    public TLGen_Peer peer;
    public int date;
    public long bid_amount;
    public int round;
    public int pos;
    public TLRPC.TL_textWithEntities message;
    public int gift_num;

    public static TLGen_StarGiftAuctionAcquiredGift TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        final TLGen_StarGiftAuctionAcquiredGift result = TLGen_StarGiftAuctionAcquiredGift.constructor != constructor ? null : new TLGen_StarGiftAuctionAcquiredGift();
        return TLdeserialize("starGiftAuctionAcquiredGift", result, stream, constructor, exception);
    }

    @Override
    public String getName() {
        return "starGiftAuctionAcquiredGift";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        flags = stream.readInt32(exception);
        name_hidden = hasFlag(flags, FLAG_0);
        peer = TLGen_Peer.TLdeserialize(stream, stream.readInt32(exception), exception);
        date = stream.readInt32(exception);
        bid_amount = stream.readInt64(exception);
        round = stream.readInt32(exception);
        pos = stream.readInt32(exception);
        if (hasFlag(flags, FLAG_1)) {
            message = TLRPC.TL_textWithEntities.TLdeserialize(stream, stream.readInt32(exception), exception);
        }
        if (hasFlag(flags, FLAG_2)) {
            gift_num = stream.readInt32(exception);
        }
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_0, name_hidden);
        flags = setFlag(flags, FLAG_1, message != null);
        stream.writeInt32(flags);
        peer.serializeToStream(stream);
        stream.writeInt32(date);
        stream.writeInt64(bid_amount);
        stream.writeInt32(round);
        stream.writeInt32(pos);
        if (hasFlag(flags, FLAG_1)) {
            message.serializeToStream(stream);
        }
        if (hasFlag(flags, FLAG_2)) {
            stream.writeInt32(gift_num);
        }
    }
}
