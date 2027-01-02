// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

public final class TLGen_InputStorePaymentPurpose_inputStorePaymentStarsGift extends TLGen_InputStorePaymentPurpose {
    public static final int constructor = 0x1d741ef7;

    public TLGen_InputUser user_id;
    public long stars;
    public String currency;
    public long amount;

    @Override
    public String getName() {
        return "inputStorePaymentStarsGift";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        user_id = TLGen_InputUser.TLdeserialize(stream, stream.readInt32(exception), exception);
        stars = stream.readInt64(exception);
        currency = stream.readString(exception);
        amount = stream.readInt64(exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        user_id.serializeToStream(stream);
        stream.writeInt64(stars);
        stream.writeString(currency);
        stream.writeInt64(amount);
    }
}
