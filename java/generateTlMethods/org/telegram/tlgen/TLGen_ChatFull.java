// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

import java.util.ArrayList;

public abstract class TLGen_ChatFull extends TLObject {
    public int flags;
    public int flags2;
    public boolean can_set_username;
    public boolean has_scheduled;
    public boolean translations_disabled;
    public boolean has_welcome_messages;
    public boolean can_view_participants;
    public boolean can_set_stickers;
    public boolean hidden_prehistory;
    public boolean can_set_location;
    public boolean can_view_stats;
    public boolean blocked;
    public boolean can_delete_channel;
    public boolean antispam;
    public boolean participants_hidden;
    public boolean stories_pinned_available;
    public boolean view_forum_as_messages;
    public boolean restricted_sponsored;
    public boolean can_view_revenue;
    public boolean paid_media_allowed;
    public boolean can_view_stars_revenue;
    public boolean paid_reactions_available;
    public boolean stargifts_available;
    public boolean paid_messages_available;
    public long id;
    public String about;
    public TLGen_ChatParticipants participants;
    public TLRPC.Photo chat_photo;
    public TLGen_PeerNotifySettings notify_settings;
    public TLGen_ExportedChatInvite exported_invite;
    public ArrayList<TLGen_BotInfo> bot_info = new ArrayList<>();
    public int pinned_msg_id;
    public int folder_id;
    public TLGen_InputGroupCall call;
    public int ttl_period;
    public TLGen_Peer groupcall_default_join_as;
    public String theme_emoticon;
    public int requests_pending;
    public ArrayList<Long> recent_requesters = new ArrayList<>();
    public TLGen_ChatReactions available_reactions = new TLGen_ChatReactions_chatReactionsNone();
    public int reactions_limit;
    public int participants_count;
    public int admins_count;
    public int kicked_count;
    public int banned_count;
    public int online_count;
    public int read_inbox_max_id;
    public int read_outbox_max_id;
    public int unread_count;
    public long migrated_from_chat_id;
    public int migrated_from_max_id;
    public TLRPC.StickerSet stickerset;
    public int available_min_id;
    public long linked_chat_id;
    public TLGen_ChannelLocation location;
    public int slowmode_seconds;
    public int slowmode_next_send_date;
    public int stats_dc;
    public int pts;
    public ArrayList<String> pending_suggestions = new ArrayList<>();
    public TLGen_Peer default_send_as;
    public TLGen_PeerStories stories;
    public TLGen_WallPaper wallpaper;
    public int boosts_applied;
    public int boosts_unrestrict;
    public TLRPC.StickerSet emojiset;
    public TLGen_BotVerification bot_verification;
    public int stargifts_count;
    public long send_paid_messages_stars;
    public TLGen_ProfileTab main_tab;
    public long guard_bot_id;
    public TLGen_ShareTheme share_theme;
    public ArrayList<TLGen_CommunityPeer> linked_peers = new ArrayList<>();
    public long inviterId;
    public int invitesCount;

    public static TLGen_ChatFull TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        return TLdeserialize("ChatFull", fromConstructor(constructor), stream, constructor, exception);
    }

    private static TLGen_ChatFull fromConstructor(int constructor) {
        switch (constructor) {
            case TLGen_ChatFull_chatFull.constructor:
                return new TLGen_ChatFull_chatFull();
            case TLGen_ChatFull_chatFull_layer177.constructor:
                return new TLGen_ChatFull_chatFull_layer177();
            case TLGen_ChatFull_chatFull_layer135.constructor:
                return new TLGen_ChatFull_chatFull_layer135();
            case TLGen_ChatFull_chatFull_layer133.constructor:
                return new TLGen_ChatFull_chatFull_layer133();
            case TLGen_ChatFull_chatFull_layer132.constructor:
                return new TLGen_ChatFull_chatFull_layer132();
            case TLGen_ChatFull_chatFull_layer131.constructor:
                return new TLGen_ChatFull_chatFull_layer131();
            case TLGen_ChatFull_chatFull_layer124.constructor:
                return new TLGen_ChatFull_chatFull_layer124();
            case TLGen_ChatFull_chatFull_layer123.constructor:
                return new TLGen_ChatFull_chatFull_layer123();
            case TLGen_ChatFull_chatFull_layer122.constructor:
                return new TLGen_ChatFull_chatFull_layer122();
            case TLGen_ChatFull_chatFull_layer121.constructor:
                return new TLGen_ChatFull_chatFull_layer121();
            case TLGen_ChatFull_chatFull_layer98.constructor:
                return new TLGen_ChatFull_chatFull_layer98();
            case TLRPC.TL_chatFull_layer144.constructor:
                return new TLRPC.TL_chatFull_layer144();
            case TLRPC.TL_chatFull_layer92.constructor:
                return new TLRPC.TL_chatFull_layer92();
            case TLRPC.TL_chatFull_layer87.constructor:
                return new TLRPC.TL_chatFull_layer87();
            case TLGen_ChatFull_channelFull.constructor:
                return new TLGen_ChatFull_channelFull();
            case TLGen_ChatFull_channelFull_layer231.constructor:
                return new TLGen_ChatFull_channelFull_layer231();
            case TLGen_ChatFull_channelFull_layer225.constructor:
                return new TLGen_ChatFull_channelFull_layer225();
            case TLGen_ChatFull_channelFull_layer212.constructor:
                return new TLGen_ChatFull_channelFull_layer212();
            case TLGen_ChatFull_channelFull_layer204.constructor:
                return new TLGen_ChatFull_channelFull_layer204();
            case TLGen_ChatFull_channelFull_layer197.constructor:
                return new TLGen_ChatFull_channelFull_layer197();
            case TLGen_ChatFull_channelFull_layer195.constructor:
                return new TLGen_ChatFull_channelFull_layer195();
            case TLGen_ChatFull_channelFull_layer177.constructor:
                return new TLGen_ChatFull_channelFull_layer177();
            case TLGen_ChatFull_channelFull_layer173.constructor:
                return new TLGen_ChatFull_channelFull_layer173();
            case TLGen_ChatFull_channelFull_layer167.constructor:
                return new TLGen_ChatFull_channelFull_layer167();
            case TLGen_ChatFull_channelFull_layer163.constructor:
                return new TLGen_ChatFull_channelFull_layer163();
            case TLGen_ChatFull_channelFull_layer135.constructor:
                return new TLGen_ChatFull_channelFull_layer135();
            case TLGen_ChatFull_channelFull_layer134.constructor:
                return new TLGen_ChatFull_channelFull_layer134();
            case TLGen_ChatFull_channelFull_layer133.constructor:
                return new TLGen_ChatFull_channelFull_layer133();
            case TLGen_ChatFull_channelFull_layer132.constructor:
                return new TLGen_ChatFull_channelFull_layer132();
            case TLGen_ChatFull_channelFull_layer131.constructor:
                return new TLGen_ChatFull_channelFull_layer131();
            case TLGen_ChatFull_channelFull_layer124.constructor:
                return new TLGen_ChatFull_channelFull_layer124();
            case TLGen_ChatFull_channelFull_layer123.constructor:
                return new TLGen_ChatFull_channelFull_layer123();
            case TLGen_ChatFull_channelFull_layer122.constructor:
                return new TLGen_ChatFull_channelFull_layer122();
            case TLGen_ChatFull_channelFull_layer121.constructor:
                return new TLGen_ChatFull_channelFull_layer121();
            case TLRPC.TL_channelFull_layer176.constructor:
                return new TLRPC.TL_channelFull_layer176();
            case TLRPC.TL_channelFull_layer144.constructor:
                return new TLRPC.TL_channelFull_layer144();
            case TLRPC.TL_channelFull_layer139.constructor:
                return new TLRPC.TL_channelFull_layer139();
            case TLRPC.TL_channelFull_layer110.constructor:
                return new TLRPC.TL_channelFull_layer110();
            case TLRPC.TL_channelFull_layer103.constructor:
                return new TLRPC.TL_channelFull_layer103();
            case TLRPC.TL_channelFull_layer101.constructor:
                return new TLRPC.TL_channelFull_layer101();
            case TLRPC.TL_channelFull_layer99.constructor:
                return new TLRPC.TL_channelFull_layer99();
            case TLRPC.TL_channelFull_layer98.constructor:
                return new TLRPC.TL_channelFull_layer98();
            case TLRPC.TL_channelFull_layer89.constructor:
                return new TLRPC.TL_channelFull_layer89();
            case TLRPC.TL_channelFull_layer72.constructor:
                return new TLRPC.TL_channelFull_layer72();
            case TLRPC.TL_channelFull_layer71.constructor:
                return new TLRPC.TL_channelFull_layer71();
            case TLRPC.TL_channelFull_layer70.constructor:
                return new TLRPC.TL_channelFull_layer70();
            case TLRPC.TL_channelFull_layer67.constructor:
                return new TLRPC.TL_channelFull_layer67();
            case TLRPC.TL_channelFull_layer52.constructor:
                return new TLRPC.TL_channelFull_layer52();
            case TLRPC.TL_channelFull_layer48.constructor:
                return new TLRPC.TL_channelFull_layer48();
            case TLRPC.TL_channelFull_old.constructor:
                return new TLRPC.TL_channelFull_old();
            case TLGen_ChatFull_communityFull.constructor:
                return new TLGen_ChatFull_communityFull();
            case TLGen_ChatFull_communityFull_layer233.constructor:
                return new TLGen_ChatFull_communityFull_layer233();
        }
        return null;
    }
}
