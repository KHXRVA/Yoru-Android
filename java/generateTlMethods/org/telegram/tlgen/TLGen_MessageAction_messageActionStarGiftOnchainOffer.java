// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.tl.TL_stars;

public final class TLGen_MessageAction_messageActionStarGiftOnchainOffer extends TLGen_MessageAction {
    public static final int constructor = 0x444a6568;

    public boolean accepted;
    public boolean declined;
    public boolean cancelled;
    public boolean expired;
    public boolean settled;
    public boolean buyer;
    public boolean cancelling;
    public long offer_id;
    public TL_stars.StarGift gift;
    public int fee_bps;
    public int expires_at;
    public String offer_address;
    public long buyer_refund;
    public long fine;

    @Override
    public String getName() {
        return "messageActionStarGiftOnchainOffer";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        flags = stream.readInt32(exception);
        accepted = hasFlag(flags, FLAG_0);
        declined = hasFlag(flags, FLAG_1);
        cancelled = hasFlag(flags, FLAG_2);
        expired = hasFlag(flags, FLAG_3);
        settled = hasFlag(flags, FLAG_6);
        buyer = hasFlag(flags, FLAG_7);
        cancelling = hasFlag(flags, FLAG_8);
        offer_id = stream.readInt64(exception);
        gift = TL_stars.StarGift.TLdeserialize(stream, stream.readInt32(exception), exception);
        amount = stream.readInt64(exception);
        fee_bps = stream.readInt32(exception);
        expires_at = stream.readInt32(exception);
        offer_address = stream.readString(exception);
        if (hasFlag(flags, FLAG_4)) {
            buyer_refund = stream.readInt64(exception);
        }
        if (hasFlag(flags, FLAG_5)) {
            fine = stream.readInt64(exception);
        }
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_0, accepted);
        flags = setFlag(flags, FLAG_1, declined);
        flags = setFlag(flags, FLAG_2, cancelled);
        flags = setFlag(flags, FLAG_3, expired);
        flags = setFlag(flags, FLAG_6, settled);
        flags = setFlag(flags, FLAG_7, buyer);
        flags = setFlag(flags, FLAG_8, cancelling);
        stream.writeInt32(flags);
        stream.writeInt64(offer_id);
        gift.serializeToStream(stream);
        stream.writeInt64(amount);
        stream.writeInt32(fee_bps);
        stream.writeInt32(expires_at);
        stream.writeString(offer_address);
        if (hasFlag(flags, FLAG_4)) {
            stream.writeInt64(buyer_refund);
        }
        if (hasFlag(flags, FLAG_5)) {
            stream.writeInt64(fine);
        }
    }
}
