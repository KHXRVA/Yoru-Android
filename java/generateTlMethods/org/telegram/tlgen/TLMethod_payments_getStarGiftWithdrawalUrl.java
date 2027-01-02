// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;

public final class TLMethod_payments_getStarGiftWithdrawalUrl extends TLMethod<TLGen_payments_StarGiftWithdrawalUrl> {
    public static final int constructor = 0xc8ca817b;

    private int flags;
    public TLGen_InputSavedStarGift stargift;
    public byte[] tmp_password;

    @Override
    public String getName() {
        return "payments.getStarGiftWithdrawalUrl";
    }

    @Override
    public TLGen_payments_StarGiftWithdrawalUrl deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLGen_payments_StarGiftWithdrawalUrl.TLdeserialize(stream, constructor, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeInt32(flags);
        stargift.serializeToStream(stream);
        stream.writeByteArray(tmp_password);
    }
}
