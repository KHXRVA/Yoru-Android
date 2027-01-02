// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;

public final class TLMethod_payments_getPaymentForm extends TLMethod<TLGen_payments_PaymentForm> {
    public static final int constructor = 0x37148dbb;

    private int flags;
    public TLGen_InputInvoice invoice;
    public TLGen_DataJSON theme_params;

    @Override
    public String getName() {
        return "payments.getPaymentForm";
    }

    @Override
    public TLGen_payments_PaymentForm deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLGen_payments_PaymentForm.TLdeserialize(stream, constructor, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_0, theme_params != null);
        stream.writeInt32(flags);
        invoice.serializeToStream(stream);
        if (hasFlag(flags, FLAG_0)) {
            theme_params.serializeToStream(stream);
        }
    }
}
