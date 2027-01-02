// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.tl.TL_stars;

public final class TLMethod_payments_getStarGiftUpgradeAttributes extends TLMethod<TL_stars.starGiftUpgradeAttributes> {
    public static final int constructor = 0x6d038b58;

    public long gift_id;

    @Override
    public String getName() {
        return "payments.getStarGiftUpgradeAttributes";
    }

    @Override
    public TL_stars.starGiftUpgradeAttributes deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TL_stars.starGiftUpgradeAttributes.TLdeserialize(stream, constructor, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeInt64(gift_id);
    }
}
