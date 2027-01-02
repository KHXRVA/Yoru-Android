// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

public class TLGen_PremiumSubscriptionOption_premiumSubscriptionOption extends TLGen_PremiumSubscriptionOption {
    public static final int constructor = 0x5f2d1df2;

    int flags;

    @Override
    public String getName() {
        return "premiumSubscriptionOption";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        flags = stream.readInt32(exception);
        current = hasFlag(flags, FLAG_1);
        can_purchase_upgrade = hasFlag(flags, FLAG_2);
        if (hasFlag(flags, FLAG_3)) {
            transaction = stream.readString(exception);
        }
        months = stream.readInt32(exception);
        currency = stream.readString(exception);
        amount = stream.readInt64(exception);
        bot_url = stream.readString(exception);
        if (hasFlag(flags, FLAG_0)) {
            store_product = stream.readString(exception);
        }
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_1, current);
        flags = setFlag(flags, FLAG_2, can_purchase_upgrade);
        stream.writeInt32(flags);
        if (hasFlag(flags, FLAG_3)) {
            stream.writeString(transaction);
        }
        stream.writeInt32(months);
        stream.writeString(currency);
        stream.writeInt64(amount);
        stream.writeString(bot_url);
        if (hasFlag(flags, FLAG_0)) {
            stream.writeString(store_product);
        }
    }
}
