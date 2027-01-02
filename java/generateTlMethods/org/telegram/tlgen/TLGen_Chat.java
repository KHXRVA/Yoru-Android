// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

import java.util.ArrayList;

public abstract class TLGen_Chat extends TLObject {
    public int flags;
    public int flags2;
    public boolean creator;
    public boolean left;
    public boolean deactivated;
    public boolean call_active;
    public boolean call_not_empty;
    public boolean noforwards;
    public boolean broadcast;
    public boolean verified;
    public boolean megagroup;
    public boolean restricted;
    public boolean signatures;
    public boolean min;
    public boolean scam;
    public boolean has_link;
    public boolean has_geo;
    public boolean slowmode_enabled;
    public boolean fake;
    public boolean gigagroup;
    public boolean join_to_send;
    public boolean join_request;
    public boolean forum;
    public boolean stories_hidden;
    public boolean stories_hidden_min;
    public boolean stories_unavailable;
    public boolean signature_profiles;
    public boolean autotranslation;
    public boolean broadcast_messages_allowed;
    public boolean monoforum;
    public boolean forum_tabs;
    public boolean in_news;
    public boolean forum_sidebar;
    public boolean collapsed_in_dialogs;
    public long id;
    public String title;
    public TLRPC.ChatPhoto photo;
    public int participants_count;
    public int date;
    public int version;
    public TLGen_InputChannel migrated_to;
    public TLRPC.TL_chatAdminRights admin_rights;
    public TLRPC.TL_chatBannedRights default_banned_rights;
    public long access_hash;
    public String username;
    public ArrayList<TLGen_RestrictionReason> restriction_reason = new ArrayList<>();
    public TLRPC.TL_chatBannedRights banned_rights;
    public ArrayList<TLGen_Username> usernames = new ArrayList<>();
    public TLGen_RecentStory stories_max_id;
    public TLRPC.PeerColor color;
    public TLRPC.PeerColor profile_color;
    public TLRPC.EmojiStatus emoji_status;
    public int level;
    public long bot_verification_icon;
    public long send_paid_messages_stars;
    public long linked_monoforum_id;
    public long linked_community_id;
    public int pinned_msg_id;
    public boolean kicked;
    public long fromMessageDialogId;
    public int fromMessageId;

    public static TLGen_Chat TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        return TLdeserialize("Chat", fromConstructor(constructor), stream, constructor, exception);
    }

    private static TLGen_Chat fromConstructor(int constructor) {
        switch (constructor) {
            case TLGen_Chat_channel.constructor:
                return new TLGen_Chat_channel();
            case TLGen_Chat_channel_layer231.constructor:
                return new TLGen_Chat_channel_layer231();
            case TLGen_Chat_channel_layer227.constructor:
                return new TLGen_Chat_channel_layer227();
            case TLGen_Chat_channel_layer163.constructor:
                return new TLGen_Chat_channel_layer163();
            case TLGen_Chat_channel_layer147.constructor:
                return new TLGen_Chat_channel_layer147();
            case TLRPC.TL_channel_layer216.constructor:
                return new TLRPC.TL_channel_layer216();
            case TLRPC.TL_channel_layer203.constructor:
                return new TLRPC.TL_channel_layer203();
            case TLRPC.TL_channel_layer199.constructor:
                return new TLRPC.TL_channel_layer199();
            case TLRPC.TL_channel_layer195.constructor:
                return new TLRPC.TL_channel_layer195();
            case TLRPC.TL_channel_layer185.constructor:
                return new TLRPC.TL_channel_layer185();
            case TLRPC.TL_channel_layer167.constructor:
                return new TLRPC.TL_channel_layer167();
            case TLRPC.TL_channel_layer166.constructor:
                return new TLRPC.TL_channel_layer166();
            case TLRPC.TL_channel_layer165.constructor:
                return new TLRPC.TL_channel_layer165();
            case TLRPC.TL_channel_layer131.constructor:
                return new TLRPC.TL_channel_layer131();
            case TLRPC.TL_channel_layer104.constructor:
                return new TLRPC.TL_channel_layer104();
            case TLRPC.TL_channel_layer92.constructor:
                return new TLRPC.TL_channel_layer92();
            case TLRPC.TL_channel_layer77.constructor:
                return new TLRPC.TL_channel_layer77();
            case TLRPC.TL_channel_layer72.constructor:
                return new TLRPC.TL_channel_layer72();
            case TLRPC.TL_channel_layer67.constructor:
                return new TLRPC.TL_channel_layer67();
            case TLRPC.TL_channel_layer48.constructor:
                return new TLRPC.TL_channel_layer48();
            case TLRPC.TL_channel_old.constructor:
                return new TLRPC.TL_channel_old();
            case TLGen_Chat_channelForbidden.constructor:
                return new TLGen_Chat_channelForbidden();
            case TLGen_Chat_channelForbidden_layer132.constructor:
                return new TLGen_Chat_channelForbidden_layer132();
            case TLGen_Chat_channelForbidden_layer67.constructor:
                return new TLGen_Chat_channelForbidden_layer67();
            case TLGen_Chat_channelForbidden_layer52.constructor:
                return new TLGen_Chat_channelForbidden_layer52();
            case TLGen_Chat_chat.constructor:
                return new TLGen_Chat_chat();
            case TLRPC.TL_chat_layer131.constructor:
                return new TLRPC.TL_chat_layer131();
            case TLRPC.TL_chat_layer92.constructor:
                return new TLRPC.TL_chat_layer92();
            case TLRPC.TL_chat_old.constructor:
                return new TLRPC.TL_chat_old();
            case TLRPC.TL_chat_old2.constructor:
                return new TLRPC.TL_chat_old2();
            case TLGen_Chat_chatEmpty.constructor:
                return new TLGen_Chat_chatEmpty();
            case TLGen_Chat_chatEmpty_layer132.constructor:
                return new TLGen_Chat_chatEmpty_layer132();
            case TLGen_Chat_chatForbidden.constructor:
                return new TLGen_Chat_chatForbidden();
            case TLGen_Chat_chatForbidden_layer132.constructor:
                return new TLGen_Chat_chatForbidden_layer132();
            case TLRPC.TL_chatForbidden_old.constructor:
                return new TLRPC.TL_chatForbidden_old();
            case TLGen_Chat_community.constructor:
                return new TLGen_Chat_community();
            case TLGen_Chat_communityForbidden.constructor:
                return new TLGen_Chat_communityForbidden();
        }
        return null;
    }
}
