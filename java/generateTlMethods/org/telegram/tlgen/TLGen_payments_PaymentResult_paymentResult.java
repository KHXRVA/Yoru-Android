// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

public final class TLGen_payments_PaymentResult_paymentResult extends TLGen_payments_PaymentResult {
    public static final int constructor = 0x4e5f810d;

    public TLGen_Updates updates;

    @Override
    public String getName() {
        return "payments.paymentResult";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        updates = TLGen_Updates.TLdeserialize(stream, stream.readInt32(exception), exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        updates.serializeToStream(stream);
    }
}
