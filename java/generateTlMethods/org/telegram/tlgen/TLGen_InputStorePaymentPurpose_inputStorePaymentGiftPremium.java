// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

public final class TLGen_InputStorePaymentPurpose_inputStorePaymentGiftPremium extends TLGen_InputStorePaymentPurpose {
    public static final int constructor = 0x616f7fe8;

    public TLGen_InputUser user_id;
    public String currency;
    public long amount;

    @Override
    public String getName() {
        return "inputStorePaymentGiftPremium";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        user_id = TLGen_InputUser.TLdeserialize(stream, stream.readInt32(exception), exception);
        currency = stream.readString(exception);
        amount = stream.readInt64(exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        user_id.serializeToStream(stream);
        stream.writeString(currency);
        stream.writeInt64(amount);
    }
}
