// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;

public final class TLMethod_payments_exportInvoice extends TLMethod<TLGen_payments_ExportedInvoice> {
    public static final int constructor = 0xf91b065;

    public TLRPC.InputMedia invoice_media;

    @Override
    public String getName() {
        return "payments.exportInvoice";
    }

    @Override
    public TLGen_payments_ExportedInvoice deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLGen_payments_ExportedInvoice.TLdeserialize(stream, constructor, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        invoice_media.serializeToStream(stream);
    }
}
