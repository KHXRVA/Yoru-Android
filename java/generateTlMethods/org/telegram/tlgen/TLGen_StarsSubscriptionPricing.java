// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

public final class TLGen_StarsSubscriptionPricing extends TLObject {
    public static final int constructor = 0x5416d58;

    public int period;
    public long amount;

    public static TLGen_StarsSubscriptionPricing TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        final TLGen_StarsSubscriptionPricing result = TLGen_StarsSubscriptionPricing.constructor != constructor ? null : new TLGen_StarsSubscriptionPricing();
        return TLdeserialize("starsSubscriptionPricing", result, stream, constructor, exception);
    }

    @Override
    public String getName() {
        return "starsSubscriptionPricing";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        period = stream.readInt32(exception);
        amount = stream.readInt64(exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeInt32(period);
        stream.writeInt64(amount);
    }
}
