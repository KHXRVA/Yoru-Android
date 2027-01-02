// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

public final class TLGen_PremiumGiftCodeOption extends TLObject {
    public static final int constructor = 0x257e962b;

    private int flags;
    public int users;
    public int months;
    public String store_product;
    public int store_quantity;
    public String currency;
    public long amount;

    public static TLGen_PremiumGiftCodeOption TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        final TLGen_PremiumGiftCodeOption result = TLGen_PremiumGiftCodeOption.constructor != constructor ? null : new TLGen_PremiumGiftCodeOption();
        return TLdeserialize("premiumGiftCodeOption", result, stream, constructor, exception);
    }

    @Override
    public String getName() {
        return "premiumGiftCodeOption";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        flags = stream.readInt32(exception);
        users = stream.readInt32(exception);
        months = stream.readInt32(exception);
        if (hasFlag(flags, FLAG_0)) {
            store_product = stream.readString(exception);
        }
        if (hasFlag(flags, FLAG_1)) {
            store_quantity = stream.readInt32(exception);
        }
        currency = stream.readString(exception);
        amount = stream.readInt64(exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeInt32(flags);
        stream.writeInt32(users);
        stream.writeInt32(months);
        if (hasFlag(flags, FLAG_0)) {
            stream.writeString(store_product);
        }
        if (hasFlag(flags, FLAG_1)) {
            stream.writeInt32(store_quantity);
        }
        stream.writeString(currency);
        stream.writeInt64(amount);
    }
}
