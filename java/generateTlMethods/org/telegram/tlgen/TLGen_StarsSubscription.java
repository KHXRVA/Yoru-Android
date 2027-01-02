// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.tl.TL_stars;

public abstract class TLGen_StarsSubscription extends TLObject {
    public int flags;
    public boolean canceled;
    public boolean can_refulfill;
    public boolean missing_balance;
    public boolean bot_canceled;
    public String id;
    public TLGen_Peer peer;
    public int until_date;
    public TLGen_StarsSubscriptionPricing pricing;
    public String chat_invite_hash;
    public String title;
    public TLGen_WebDocument photo;
    public String invoice_slug;

    public static TLGen_StarsSubscription TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        return TLdeserialize("StarsSubscription", fromConstructor(constructor), stream, constructor, exception);
    }

    private static TLGen_StarsSubscription fromConstructor(int constructor) {
        switch (constructor) {
            case TLGen_StarsSubscription_starsSubscription.constructor:
                return new TLGen_StarsSubscription_starsSubscription();
            case TLGen_StarsSubscription_starsSubscription_layer192.constructor:
                return new TLGen_StarsSubscription_starsSubscription_layer192();
            case TL_stars.TL_starsSubscription_old.constructor:
                return new TL_stars.TL_starsSubscription_old();
        }
        return null;
    }
}
