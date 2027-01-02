// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLRPC;

public class TLGen_MessageAction_messageActionGiftCode extends TLGen_MessageAction {
    public static final int constructor = 0x31c48347;

    public boolean via_giveaway;
    public boolean unclaimed;
    public TLGen_Peer boost_peer;
    public String slug;
    public TLRPC.TL_textWithEntities message;

    @Override
    public String getName() {
        return "messageActionGiftCode";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        flags = stream.readInt32(exception);
        via_giveaway = hasFlag(flags, FLAG_0);
        unclaimed = hasFlag(flags, FLAG_5);
        if (hasFlag(flags, FLAG_1)) {
            boost_peer = TLGen_Peer.TLdeserialize(stream, stream.readInt32(exception), exception);
        }
        days = stream.readInt32(exception);
        slug = stream.readString(exception);
        if (hasFlag(flags, FLAG_2)) {
            currency = stream.readString(exception);
            amount = stream.readInt64(exception);
        }
        if (hasFlag(flags, FLAG_3)) {
            cryptoCurrency = stream.readString(exception);
            cryptoAmount = stream.readInt64(exception);
        }
        if (hasFlag(flags, FLAG_4)) {
            message = TLRPC.TL_textWithEntities.TLdeserialize(stream, stream.readInt32(exception), exception);
        }
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_0, via_giveaway);
        flags = setFlag(flags, FLAG_5, unclaimed);
        stream.writeInt32(flags);
        if (hasFlag(flags, FLAG_1)) {
            boost_peer.serializeToStream(stream);
        }
        stream.writeInt32(days);
        stream.writeString(slug);
        if (hasFlag(flags, FLAG_2)) {
            stream.writeString(currency);
            stream.writeInt64(amount);
        }
        if (hasFlag(flags, FLAG_3)) {
            stream.writeString(cryptoCurrency);
            stream.writeInt64(cryptoAmount);
        }
        if (hasFlag(flags, FLAG_4)) {
            message.serializeToStream(stream);
        }
    }
}
