// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;

public final class TLMethod_payments_getBankCardData extends TLMethod<TLGen_payments_BankCardData> {
    public static final int constructor = 0x2e79d779;

    public String number;

    @Override
    public String getName() {
        return "payments.getBankCardData";
    }

    @Override
    public TLGen_payments_BankCardData deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLGen_payments_BankCardData.TLdeserialize(stream, constructor, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeString(number);
    }
}
