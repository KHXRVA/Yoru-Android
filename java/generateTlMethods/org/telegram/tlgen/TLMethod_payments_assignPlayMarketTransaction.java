// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;

public final class TLMethod_payments_assignPlayMarketTransaction extends TLMethod<TLGen_Updates> {
    public static final int constructor = 0xdffd50d3;

    public TLGen_DataJSON receipt;
    public TLGen_InputStorePaymentPurpose purpose;

    @Override
    public String getName() {
        return "payments.assignPlayMarketTransaction";
    }

    @Override
    public TLGen_Updates deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLGen_Updates.TLdeserialize(stream, constructor, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        receipt.serializeToStream(stream);
        purpose.serializeToStream(stream);
    }
}
