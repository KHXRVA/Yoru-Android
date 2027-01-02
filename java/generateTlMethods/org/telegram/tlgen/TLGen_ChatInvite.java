// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

import java.util.ArrayList;

public abstract class TLGen_ChatInvite extends TLObject {
    public boolean channel;
    public boolean megagroup;
    public boolean request_needed;
    public String title;
    public String about;
    public TLRPC.Photo photo;
    public int participants_count;
    public ArrayList<TLGen_User> participants = new ArrayList<>();
    public TLGen_Chat chat;
    public int expires;
    public boolean verified;
    public boolean scam;
    public boolean fake;
    public boolean can_refulfill_subscription;
    public int color;
    public TLGen_StarsSubscriptionPricing subscription_pricing;
    public long subscription_form_id;

    public static TLGen_ChatInvite TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        return TLdeserialize("ChatInvite", fromConstructor(constructor), stream, constructor, exception);
    }

    private static TLGen_ChatInvite fromConstructor(int constructor) {
        switch (constructor) {
            case TLGen_ChatInvite_chatInvite.constructor:
                return new TLGen_ChatInvite_chatInvite();
            case TLGen_ChatInvite_chatInvite_layer195.constructor:
                return new TLGen_ChatInvite_chatInvite_layer195();
            case TLGen_ChatInvite_chatInvite_layer185.constructor:
                return new TLGen_ChatInvite_chatInvite_layer185();
            case TLRPC.TL_chatInvite_layer165.constructor:
                return new TLRPC.TL_chatInvite_layer165();
            case TLGen_ChatInvite_chatInviteAlready.constructor:
                return new TLGen_ChatInvite_chatInviteAlready();
            case TLGen_ChatInvite_chatInvitePeek.constructor:
                return new TLGen_ChatInvite_chatInvitePeek();
        }
        return null;
    }
}
