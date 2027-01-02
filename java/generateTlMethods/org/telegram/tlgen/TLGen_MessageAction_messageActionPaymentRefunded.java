// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

public final class TLGen_MessageAction_messageActionPaymentRefunded extends TLGen_MessageAction {
    public static final int constructor = 0x41b3e202;

    public TLGen_Peer peer;
    public byte[] payload;
    public TLGen_PaymentCharge charge;

    @Override
    public String getName() {
        return "messageActionPaymentRefunded";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        flags = stream.readInt32(exception);
        peer = TLGen_Peer.TLdeserialize(stream, stream.readInt32(exception), exception);
        currency = stream.readString(exception);
        total_amount = stream.readInt64(exception);
        if (hasFlag(flags, FLAG_0)) {
            payload = stream.readByteArray(exception);
        }
        charge = TLGen_PaymentCharge.TLdeserialize(stream, stream.readInt32(exception), exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeInt32(flags);
        peer.serializeToStream(stream);
        stream.writeString(currency);
        stream.writeInt64(total_amount);
        if (hasFlag(flags, FLAG_0)) {
            stream.writeByteArray(payload);
        }
        charge.serializeToStream(stream);
    }
}
