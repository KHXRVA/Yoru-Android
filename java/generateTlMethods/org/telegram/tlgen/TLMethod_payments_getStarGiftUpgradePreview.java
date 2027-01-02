// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;

public final class TLMethod_payments_getStarGiftUpgradePreview extends TLMethod<TLGen_payments_StarGiftUpgradePreview> {
    public static final int constructor = 0x9c9abcb1;

    public long gift_id;

    @Override
    public String getName() {
        return "payments.getStarGiftUpgradePreview";
    }

    @Override
    public TLGen_payments_StarGiftUpgradePreview deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLGen_payments_StarGiftUpgradePreview.TLdeserialize(stream, constructor, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeInt64(gift_id);
    }
}
