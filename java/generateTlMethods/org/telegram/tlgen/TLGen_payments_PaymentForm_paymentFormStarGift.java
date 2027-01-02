// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

public final class TLGen_payments_PaymentForm_paymentFormStarGift extends TLGen_payments_PaymentForm {
    public static final int constructor = 0xb425cfe1;

    @Override
    public String getName() {
        return "payments.paymentFormStarGift";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        form_id = stream.readInt64(exception);
        invoice = TLGen_Invoice.TLdeserialize(stream, stream.readInt32(exception), exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeInt64(form_id);
        invoice.serializeToStream(stream);
    }
}
