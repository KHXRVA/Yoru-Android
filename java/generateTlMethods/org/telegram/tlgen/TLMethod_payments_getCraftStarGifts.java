// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;

public final class TLMethod_payments_getCraftStarGifts extends TLMethod<TLGen_payments_SavedStarGifts> {
    public static final int constructor = 0xfd05dd00;

    public long gift_id;
    public String offset;
    public int limit;

    @Override
    public String getName() {
        return "payments.getCraftStarGifts";
    }

    @Override
    public TLGen_payments_SavedStarGifts deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLGen_payments_SavedStarGifts.TLdeserialize(stream, constructor, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeInt64(gift_id);
        stream.writeString(offset);
        stream.writeInt32(limit);
    }
}
