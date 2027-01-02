// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;

public final class TLMethod_payments_getUniqueStarGift extends TLMethod<TLGen_payments_UniqueStarGift> {
    public static final int constructor = 0xa1974d72;

    public String slug;

    @Override
    public String getName() {
        return "payments.getUniqueStarGift";
    }

    @Override
    public TLGen_payments_UniqueStarGift deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLGen_payments_UniqueStarGift.TLdeserialize(stream, constructor, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeString(slug);
    }
}
