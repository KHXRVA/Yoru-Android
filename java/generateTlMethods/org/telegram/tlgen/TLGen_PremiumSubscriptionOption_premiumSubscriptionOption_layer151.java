// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;

final class TLGen_PremiumSubscriptionOption_premiumSubscriptionOption_layer151 extends TLGen_PremiumSubscriptionOption_premiumSubscriptionOption {
    public static final int constructor = 0xb6f11ebe;

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        flags = stream.readInt32(exception);
        flags &= ~FLAG_3;
        current = hasFlag(flags, FLAG_1);
        can_purchase_upgrade = hasFlag(flags, FLAG_2);
        months = stream.readInt32(exception);
        currency = stream.readString(exception);
        amount = stream.readInt64(exception);
        bot_url = stream.readString(exception);
        if (hasFlag(flags, FLAG_0)) {
            store_product = stream.readString(exception);
        }
    }
}
