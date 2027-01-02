// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

public final class TLGen_InputStorePaymentPurpose_inputStorePaymentAuthCode extends TLGen_InputStorePaymentPurpose {
    public static final int constructor = 0x3fc18057;

    private int flags;
    public boolean restore;
    public String phone_number;
    public String phone_code_hash;
    public int premium_days;
    public String currency;
    public long amount;

    @Override
    public String getName() {
        return "inputStorePaymentAuthCode";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        flags = stream.readInt32(exception);
        restore = hasFlag(flags, FLAG_0);
        phone_number = stream.readString(exception);
        phone_code_hash = stream.readString(exception);
        premium_days = stream.readInt32(exception);
        currency = stream.readString(exception);
        amount = stream.readInt64(exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_0, restore);
        stream.writeInt32(flags);
        stream.writeString(phone_number);
        stream.writeString(phone_code_hash);
        stream.writeInt32(premium_days);
        stream.writeString(currency);
        stream.writeInt64(amount);
    }
}
