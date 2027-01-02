// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

public final class TLGen_payments_StarGiftWithdrawalUrl extends TLObject {
    public static final int constructor = 0x84aa3a9c;

    public String url;

    public static TLGen_payments_StarGiftWithdrawalUrl TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        final TLGen_payments_StarGiftWithdrawalUrl result = TLGen_payments_StarGiftWithdrawalUrl.constructor != constructor ? null : new TLGen_payments_StarGiftWithdrawalUrl();
        return TLdeserialize("payments.starGiftWithdrawalUrl", result, stream, constructor, exception);
    }

    @Override
    public String getName() {
        return "payments.starGiftWithdrawalUrl";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        url = stream.readString(exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeString(url);
    }
}
