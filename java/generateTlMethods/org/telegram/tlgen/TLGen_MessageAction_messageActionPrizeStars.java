// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

public final class TLGen_MessageAction_messageActionPrizeStars extends TLGen_MessageAction {
    public static final int constructor = 0xb00c47a2;

    public boolean unclaimed;
    public long stars;
    public String transaction_id;
    public TLGen_Peer boost_peer;
    public int giveaway_msg_id;

    @Override
    public String getName() {
        return "messageActionPrizeStars";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        flags = stream.readInt32(exception);
        unclaimed = hasFlag(flags, FLAG_0);
        stars = stream.readInt64(exception);
        transaction_id = stream.readString(exception);
        boost_peer = TLGen_Peer.TLdeserialize(stream, stream.readInt32(exception), exception);
        giveaway_msg_id = stream.readInt32(exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_0, unclaimed);
        stream.writeInt32(flags);
        stream.writeInt64(stars);
        stream.writeString(transaction_id);
        boost_peer.serializeToStream(stream);
        stream.writeInt32(giveaway_msg_id);
    }
}
