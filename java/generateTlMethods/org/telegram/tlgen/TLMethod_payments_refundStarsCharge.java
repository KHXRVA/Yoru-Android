// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;

public final class TLMethod_payments_refundStarsCharge extends TLMethod<TLGen_Updates> {
    public static final int constructor = 0x25ae8f4a;

    public TLGen_InputUser user_id;
    public String charge_id;

    @Override
    public String getName() {
        return "payments.refundStarsCharge";
    }

    @Override
    public TLGen_Updates deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLGen_Updates.TLdeserialize(stream, constructor, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        user_id.serializeToStream(stream);
        stream.writeString(charge_id);
    }
}
