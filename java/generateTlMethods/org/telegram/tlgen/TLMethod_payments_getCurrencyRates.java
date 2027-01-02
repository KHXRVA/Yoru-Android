// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;

public final class TLMethod_payments_getCurrencyRates extends TLMethod<TLGen_payments_CurrencyRates> {
    public static final int constructor = 0xd35983e8;

    @Override
    public String getName() {
        return "payments.getCurrencyRates";
    }

    @Override
    public TLGen_payments_CurrencyRates deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLGen_payments_CurrencyRates.TLdeserialize(stream, constructor, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
    }
}
