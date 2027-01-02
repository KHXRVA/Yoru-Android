// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLEnumObject;
import org.telegram.tgnet.TLMethod;

public final class TLMethod_payments_canPurchaseStore extends TLMethod<TLEnumObject<TLGen_Bool>> {
    public static final int constructor = 0x4fdc5ea7;

    public TLGen_InputStorePaymentPurpose purpose;

    @Override
    public String getName() {
        return "payments.canPurchaseStore";
    }

    @Override
    public TLEnumObject<TLGen_Bool> deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLEnumObject.TLdeserialize(stream, constructor, exception, TLGen_Bool::TLdeserialize);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        purpose.serializeToStream(stream);
    }
}
