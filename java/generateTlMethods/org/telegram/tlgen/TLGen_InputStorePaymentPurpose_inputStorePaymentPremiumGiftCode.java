// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;

import java.util.ArrayList;

public final class TLGen_InputStorePaymentPurpose_inputStorePaymentPremiumGiftCode extends TLGen_InputStorePaymentPurpose {
    public static final int constructor = 0xfb790393;

    public int flags;
    public ArrayList<TLGen_InputUser> users = new ArrayList<>();
    public TLGen_InputPeer boost_peer;
    public String currency;
    public long amount;
    public TLRPC.TL_textWithEntities message;

    @Override
    public String getName() {
        return "inputStorePaymentPremiumGiftCode";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        flags = stream.readInt32(exception);
        users = Vector.deserialize(stream, TLGen_InputUser::TLdeserialize, exception);
        if (hasFlag(flags, FLAG_0)) {
            boost_peer = TLGen_InputPeer.TLdeserialize(stream, stream.readInt32(exception), exception);
        }
        currency = stream.readString(exception);
        amount = stream.readInt64(exception);
        if (hasFlag(flags, FLAG_1)) {
            message = TLRPC.TL_textWithEntities.TLdeserialize(stream, stream.readInt32(exception), exception);
        }
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeInt32(flags);
        Vector.serialize(stream, users);
        if (hasFlag(flags, FLAG_0)) {
            boost_peer.serializeToStream(stream);
        }
        stream.writeString(currency);
        stream.writeInt64(amount);
        if (hasFlag(flags, FLAG_1)) {
            message.serializeToStream(stream);
        }
    }
}
