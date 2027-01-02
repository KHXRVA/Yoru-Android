// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;

public final class TLMethod_payments_sendPaymentForm extends TLMethod<TLGen_payments_PaymentResult> {
    public static final int constructor = 0x2d03522f;

    public int flags;
    public long form_id;
    public TLGen_InputInvoice invoice;
    public String requested_info_id;
    public String shipping_option_id;
    public TLGen_InputPaymentCredentials credentials;
    public long tip_amount;

    @Override
    public String getName() {
        return "payments.sendPaymentForm";
    }

    @Override
    public TLGen_payments_PaymentResult deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLGen_payments_PaymentResult.TLdeserialize(stream, constructor, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_0, requested_info_id != null);
        flags = setFlag(flags, FLAG_1, shipping_option_id != null);
        stream.writeInt32(flags);
        stream.writeInt64(form_id);
        invoice.serializeToStream(stream);
        if (hasFlag(flags, FLAG_0)) {
            stream.writeString(requested_info_id);
        }
        if (hasFlag(flags, FLAG_1)) {
            stream.writeString(shipping_option_id);
        }
        credentials.serializeToStream(stream);
        if (hasFlag(flags, FLAG_2)) {
            stream.writeInt64(tip_amount);
        }
    }
}
