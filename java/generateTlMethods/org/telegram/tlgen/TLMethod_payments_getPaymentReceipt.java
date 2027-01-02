// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;

public final class TLMethod_payments_getPaymentReceipt extends TLMethod<TLGen_payments_PaymentReceipt> {
    public static final int constructor = 0x2478d1cc;

    public TLGen_InputPeer peer;
    public int msg_id;

    @Override
    public String getName() {
        return "payments.getPaymentReceipt";
    }

    @Override
    public TLGen_payments_PaymentReceipt deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLGen_payments_PaymentReceipt.TLdeserialize(stream, constructor, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        peer.serializeToStream(stream);
        stream.writeInt32(msg_id);
    }
}
