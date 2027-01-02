// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;

public final class TLMethod_payments_checkCanSendGift extends TLMethod<TLGen_payments_CheckCanSendGiftResult> {
    public static final int constructor = 0xc0c4edc9;

    public long gift_id;

    @Override
    public String getName() {
        return "payments.checkCanSendGift";
    }

    @Override
    public TLGen_payments_CheckCanSendGiftResult deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLGen_payments_CheckCanSendGiftResult.TLdeserialize(stream, constructor, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeInt64(gift_id);
    }
}
