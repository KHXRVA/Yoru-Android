// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

import java.util.ArrayList;

public abstract class TLGen_ExportedChatInvite extends TLObject {
    public int flags;
    public boolean revoked;
    public boolean permanent;
    public boolean request_needed;
    public String link;
    public long admin_id;
    public int date;
    public int start_date;
    public int expire_date;
    public int usage_limit;
    public int usage;
    public int requested;
    public int subscription_expired;
    public String title;
    public TLGen_StarsSubscriptionPricing subscription_pricing;
    public ArrayList<TLGen_User> importers;
    public boolean expired;

    public static TLGen_ExportedChatInvite TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        return TLdeserialize("ExportedChatInvite", fromConstructor(constructor), stream, constructor, exception);
    }

    private static TLGen_ExportedChatInvite fromConstructor(int constructor) {
        switch (constructor) {
            case TLGen_ExportedChatInvite_chatInviteExported.constructor:
                return new TLGen_ExportedChatInvite_chatInviteExported();
            case TLGen_ExportedChatInvite_chatInviteExported_layer185.constructor:
                return new TLGen_ExportedChatInvite_chatInviteExported_layer185();
            case TLGen_ExportedChatInvite_chatInviteExported_layer133.constructor:
                return new TLGen_ExportedChatInvite_chatInviteExported_layer133();
            case TLGen_ExportedChatInvite_chatInviteExported_layer132.constructor:
                return new TLGen_ExportedChatInvite_chatInviteExported_layer132();
            case TLRPC.TL_chatInviteEmpty_layer122.constructor:
                return new TLRPC.TL_chatInviteEmpty_layer122();
            case TLRPC.TL_chatInviteExported_layer122.constructor:
                return new TLRPC.TL_chatInviteExported_layer122();
            case TLGen_ExportedChatInvite_chatInvitePublicJoinRequests.constructor:
                return new TLGen_ExportedChatInvite_chatInvitePublicJoinRequests();
        }
        return null;
    }
}
