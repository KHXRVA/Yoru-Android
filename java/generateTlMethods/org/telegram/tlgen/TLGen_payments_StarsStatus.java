// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.tl.TL_stars;

import java.util.ArrayList;

public abstract class TLGen_payments_StarsStatus extends TLObject {
    public int flags;
    public TL_stars.StarsAmount balance = TL_stars.StarsAmount.ofStars(0);
    public ArrayList<TLGen_StarsSubscription> subscriptions = new ArrayList<>();
    public String subscriptions_next_offset;
    public long subscriptions_missing_balance;
    public ArrayList<TL_stars.StarsTransaction> history = new ArrayList<>();
    public String next_offset;
    public ArrayList<TLGen_Chat> chats = new ArrayList<>();
    public ArrayList<TLGen_User> users = new ArrayList<>();

    public static TLGen_payments_StarsStatus TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        return TLdeserialize("payments.StarsStatus", fromConstructor(constructor), stream, constructor, exception);
    }

    private static TLGen_payments_StarsStatus fromConstructor(int constructor) {
        switch (constructor) {
            case TLGen_payments_StarsStatus_starsStatus.constructor:
                return new TLGen_payments_StarsStatus_starsStatus();
            case TL_stars.TL_payments_starsStatus_layer194.constructor:
                return new TL_stars.TL_payments_starsStatus_layer194();
        }
        return null;
    }
}
