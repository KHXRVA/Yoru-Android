// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;

public final class TLMethod_payments_sendStarsForm extends TLMethod<TLGen_payments_PaymentResult> {
    public static final int constructor = 0x7998c914;

    public long form_id;
    public TLGen_InputInvoice invoice;

    @Override
    public String getName() {
        return "payments.sendStarsForm";
    }

    @Override
    public TLGen_payments_PaymentResult deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLGen_payments_PaymentResult.TLdeserialize(stream, constructor, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeInt64(form_id);
        invoice.serializeToStream(stream);
    }
}
