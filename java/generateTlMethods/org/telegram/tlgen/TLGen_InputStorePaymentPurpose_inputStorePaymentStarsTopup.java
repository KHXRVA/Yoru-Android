// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

public class TLGen_InputStorePaymentPurpose_inputStorePaymentStarsTopup extends TLGen_InputStorePaymentPurpose {
    public static final int constructor = 0xf9a2a6cb;

    int flags;
    public long stars;
    public String currency;
    public long amount;
    public TLGen_InputPeer spend_purpose_peer;

    @Override
    public String getName() {
        return "inputStorePaymentStarsTopup";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        flags = stream.readInt32(exception);
        stars = stream.readInt64(exception);
        currency = stream.readString(exception);
        amount = stream.readInt64(exception);
        if (hasFlag(flags, FLAG_0)) {
            spend_purpose_peer = TLGen_InputPeer.TLdeserialize(stream, stream.readInt32(exception), exception);
        }
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_0, spend_purpose_peer != null);
        stream.writeInt32(flags);
        stream.writeInt64(stars);
        stream.writeString(currency);
        stream.writeInt64(amount);
        if (hasFlag(flags, FLAG_0)) {
            spend_purpose_peer.serializeToStream(stream);
        }
    }
}
