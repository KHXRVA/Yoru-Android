// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

public final class TLGen_PaymentCharge extends TLObject {
    public static final int constructor = 0xea02c27e;

    public String id;
    public String provider_charge_id;

    public static TLGen_PaymentCharge TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        final TLGen_PaymentCharge result = TLGen_PaymentCharge.constructor != constructor ? null : new TLGen_PaymentCharge();
        return TLdeserialize("paymentCharge", result, stream, constructor, exception);
    }

    @Override
    public String getName() {
        return "paymentCharge";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        id = stream.readString(exception);
        provider_charge_id = stream.readString(exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeString(id);
        stream.writeString(provider_charge_id);
    }
}
