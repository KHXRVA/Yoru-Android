// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLRPC;

public final class TLGen_InputInvoice_inputInvoiceStarGiftAuctionBid extends TLGen_InputInvoice {
    public static final int constructor = 0x1ecafa10;

    private int flags;
    public boolean hide_name;
    public boolean update_bid;
    public TLGen_InputPeer peer;
    public long gift_id;
    public long bid_amount;
    public TLRPC.TL_textWithEntities message;

    @Override
    public String getName() {
        return "inputInvoiceStarGiftAuctionBid";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        flags = stream.readInt32(exception);
        hide_name = hasFlag(flags, FLAG_0);
        update_bid = hasFlag(flags, FLAG_2);
        if (hasFlag(flags, FLAG_3)) {
            peer = TLGen_InputPeer.TLdeserialize(stream, stream.readInt32(exception), exception);
        }
        gift_id = stream.readInt64(exception);
        bid_amount = stream.readInt64(exception);
        if (hasFlag(flags, FLAG_1)) {
            message = TLRPC.TL_textWithEntities.TLdeserialize(stream, stream.readInt32(exception), exception);
        }
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_0, hide_name);
        flags = setFlag(flags, FLAG_2, update_bid);
        flags = setFlag(flags, FLAG_3, peer != null);
        flags = setFlag(flags, FLAG_1, message != null);
        stream.writeInt32(flags);
        if (hasFlag(flags, FLAG_3)) {
            peer.serializeToStream(stream);
        }
        stream.writeInt64(gift_id);
        stream.writeInt64(bid_amount);
        if (hasFlag(flags, FLAG_1)) {
            message.serializeToStream(stream);
        }
    }
}
