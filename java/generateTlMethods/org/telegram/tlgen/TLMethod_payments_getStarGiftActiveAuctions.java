// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;

public final class TLMethod_payments_getStarGiftActiveAuctions extends TLMethod<TLGen_payments_StarGiftActiveAuctions> {
    public static final int constructor = 0xa5d0514d;

    public long hash;

    @Override
    public String getName() {
        return "payments.getStarGiftActiveAuctions";
    }

    @Override
    public TLGen_payments_StarGiftActiveAuctions deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLGen_payments_StarGiftActiveAuctions.TLdeserialize(stream, constructor, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeInt64(hash);
    }
}
