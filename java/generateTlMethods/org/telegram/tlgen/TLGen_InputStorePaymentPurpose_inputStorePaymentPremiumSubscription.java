// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

public final class TLGen_InputStorePaymentPurpose_inputStorePaymentPremiumSubscription extends TLGen_InputStorePaymentPurpose {
    public static final int constructor = 0xa6751e66;

    private int flags;
    public boolean restore;
    public boolean upgrade;

    @Override
    public String getName() {
        return "inputStorePaymentPremiumSubscription";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        flags = stream.readInt32(exception);
        restore = hasFlag(flags, FLAG_0);
        upgrade = hasFlag(flags, FLAG_1);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_0, restore);
        flags = setFlag(flags, FLAG_1, upgrade);
        stream.writeInt32(flags);
    }
}
