// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;

public final class TLMethod_payments_validateRequestedInfo extends TLMethod<TLGen_payments_ValidatedRequestedInfo> {
    public static final int constructor = 0xb6c8f12b;

    private int flags;
    public boolean save;
    public TLGen_InputInvoice invoice;
    public TLGen_PaymentRequestedInfo info;

    @Override
    public String getName() {
        return "payments.validateRequestedInfo";
    }

    @Override
    public TLGen_payments_ValidatedRequestedInfo deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLGen_payments_ValidatedRequestedInfo.TLdeserialize(stream, constructor, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_0, save);
        stream.writeInt32(flags);
        invoice.serializeToStream(stream);
        info.serializeToStream(stream);
    }
}
