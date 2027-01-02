// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

public final class TLGen_account_PaidMessagesRevenue extends TLObject {
    public static final int constructor = 0x1e109708;

    public long stars_amount;

    public static TLGen_account_PaidMessagesRevenue TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        final TLGen_account_PaidMessagesRevenue result = TLGen_account_PaidMessagesRevenue.constructor != constructor ? null : new TLGen_account_PaidMessagesRevenue();
        return TLdeserialize("account.paidMessagesRevenue", result, stream, constructor, exception);
    }

    @Override
    public String getName() {
        return "account.paidMessagesRevenue";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        stars_amount = stream.readInt64(exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeInt64(stars_amount);
    }
}
