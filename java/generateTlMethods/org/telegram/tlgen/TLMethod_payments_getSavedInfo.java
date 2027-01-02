// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;

public final class TLMethod_payments_getSavedInfo extends TLMethod<TLGen_payments_SavedInfo> {
    public static final int constructor = 0x227d824b;

    @Override
    public String getName() {
        return "payments.getSavedInfo";
    }

    @Override
    public TLGen_payments_SavedInfo deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLGen_payments_SavedInfo.TLdeserialize(stream, constructor, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
    }
}
