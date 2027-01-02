// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

public abstract class TLGen_PremiumSubscriptionOption extends TLObject {
    public boolean current;
    public boolean can_purchase_upgrade;
    public String transaction;
    public int months;
    public String currency;
    public long amount;
    public String bot_url;
    public String store_product;

    public static TLGen_PremiumSubscriptionOption TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        return TLdeserialize("PremiumSubscriptionOption", fromConstructor(constructor), stream, constructor, exception);
    }

    private static TLGen_PremiumSubscriptionOption fromConstructor(int constructor) {
        switch (constructor) {
            case TLGen_PremiumSubscriptionOption_premiumSubscriptionOption.constructor:
                return new TLGen_PremiumSubscriptionOption_premiumSubscriptionOption();
            case TLGen_PremiumSubscriptionOption_premiumSubscriptionOption_layer151.constructor:
                return new TLGen_PremiumSubscriptionOption_premiumSubscriptionOption_layer151();
        }
        return null;
    }
}
