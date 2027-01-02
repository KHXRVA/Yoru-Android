// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

public final class TLGen_payments_PaymentResult_paymentVerificationNeeded extends TLGen_payments_PaymentResult {
    public static final int constructor = 0xd8411139;

    public String url;

    @Override
    public String getName() {
        return "payments.paymentVerificationNeeded";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        url = stream.readString(exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeString(url);
    }
}
