// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_wallet;

public abstract class TLGen_UserFull extends TLObject {
    public int flags;
    public boolean blocked;
    public boolean phone_calls_available;
    public boolean phone_calls_private;
    public boolean can_pin_message;
    public boolean has_scheduled;
    public boolean video_calls_available;
    public boolean voice_messages_forbidden;
    public boolean translations_disabled;
    public boolean stories_pinned_available;
    public boolean blocked_my_stories_from;
    public boolean wallpaper_overridden;
    public boolean contact_require_premium;
    public boolean read_dates_private;
    public int flags2;
    public boolean sponsored_enabled;
    public boolean can_view_revenue;
    public boolean bot_can_manage_emoji_status;
    public boolean display_gifts_button;
    public boolean noforwards_my_enabled;
    public boolean noforwards_peer_enabled;
    public boolean unofficial_security_risk;
    public long id;
    public String about;
    public TLGen_PeerSettings settings;
    public TLRPC.Photo personal_photo;
    public TLRPC.Photo profile_photo;
    public TLRPC.Photo fallback_photo;
    public TLGen_PeerNotifySettings notify_settings;
    public TLGen_BotInfo bot_info;
    public int pinned_msg_id;
    public int common_chats_count;
    public int folder_id;
    public int ttl_period;
    public TLGen_ChatTheme theme;
    public String private_forward_name;
    public TLRPC.TL_chatAdminRights bot_group_admin_rights;
    public TLRPC.TL_chatAdminRights bot_broadcast_admin_rights;
    public TLGen_WallPaper wallpaper;
    public TLGen_PeerStories stories;
    public TLGen_BusinessWorkHours business_work_hours;
    public TLGen_BusinessLocation business_location;
    public TLGen_BusinessGreetingMessage business_greeting_message;
    public TLGen_BusinessAwayMessage business_away_message;
    public TLGen_BusinessIntro business_intro;
    public TLGen_Birthday birthday;
    public long personal_channel_id;
    public int personal_channel_message;
    public int stargifts_count;
    public TLGen_StarRefProgram starref_program;
    public TLGen_BotVerification bot_verification;
    public long send_paid_messages_stars;
    public TLGen_DisallowedGiftsSettings disallowed_stargifts;
    public TLGen_StarsRating stars_rating;
    public TLGen_StarsRating stars_my_pending_rating;
    public int stars_my_pending_rating_date;
    public TLGen_ProfileTab main_tab;
    public TLRPC.Document saved_music;
    public TLRPC.TL_textWithEntities note;
    public long bot_manager_id;
    public TL_wallet.card wallet_card;
    public TLGen_ShareTheme share_theme;
    public TLGen_BotProfileWidget bot_profile_widget;
    public TLGen_User user;

    public static TLGen_UserFull TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        return TLdeserialize("UserFull", fromConstructor(constructor), stream, constructor, exception);
    }

    private static TLGen_UserFull fromConstructor(int constructor) {
        switch (constructor) {
            case TLGen_UserFull_userFull.constructor:
                return new TLGen_UserFull_userFull();
            case TLGen_UserFull_userFull_layer234.constructor:
                return new TLGen_UserFull_userFull_layer234();
            case TLGen_UserFull_userFull_layer231.constructor:
                return new TLGen_UserFull_userFull_layer231();
            case TLGen_UserFull_userFull_layer223.constructor:
                return new TLGen_UserFull_userFull_layer223();
            case TLGen_UserFull_userFull_layer215.constructor:
                return new TLGen_UserFull_userFull_layer215();
            case TLGen_UserFull_userFull_layer213.constructor:
                return new TLGen_UserFull_userFull_layer213();
            case TLGen_UserFull_userFull_layer212.constructor:
                return new TLGen_UserFull_userFull_layer212();
            case TLGen_UserFull_userFull_layer210.constructor:
                return new TLGen_UserFull_userFull_layer210();
            case TLGen_UserFull_userFull_layer209.constructor:
                return new TLGen_UserFull_userFull_layer209();
            case TLGen_UserFull_userFull_layer200.constructor:
                return new TLGen_UserFull_userFull_layer200();
            case TLGen_UserFull_userFull_layer199.constructor:
                return new TLGen_UserFull_userFull_layer199();
            case TLGen_UserFull_userFull_layer195.constructor:
                return new TLGen_UserFull_userFull_layer195();
            case TLGen_UserFull_userFull_layer194.constructor:
                return new TLGen_UserFull_userFull_layer194();
            case TLGen_UserFull_userFull_layer188.constructor:
                return new TLGen_UserFull_userFull_layer188();
            case TLGen_UserFull_userFull_layer176.constructor:
                return new TLGen_UserFull_userFull_layer176();
            case TLGen_UserFull_userFull_layer175.constructor:
                return new TLGen_UserFull_userFull_layer175();
            case TLGen_UserFull_userFull_layer159.constructor:
                return new TLGen_UserFull_userFull_layer159();
            case TLGen_UserFull_userFull_layer157.constructor:
                return new TLGen_UserFull_userFull_layer157();
            case TLGen_UserFull_userFull_layer150.constructor:
                return new TLGen_UserFull_userFull_layer150();
            case TLGen_UserFull_userFull_layer143.constructor:
                return new TLGen_UserFull_userFull_layer143();
            case TLGen_UserFull_userFull_layer139.constructor:
                return new TLGen_UserFull_userFull_layer139();
            case TLRPC.TL_userFull_layer162.constructor:
                return new TLRPC.TL_userFull_layer162();
            case TLRPC.TL_userFull_layer134.constructor:
                return new TLRPC.TL_userFull_layer134();
            case TLRPC.TL_userFull_layer131.constructor:
                return new TLRPC.TL_userFull_layer131();
            case TLRPC.TL_userFull_layer123.constructor:
                return new TLRPC.TL_userFull_layer123();
            case TLRPC.TL_userFull_layer101.constructor:
                return new TLRPC.TL_userFull_layer101();
            case TLRPC.TL_userFull_layer98.constructor:
                return new TLRPC.TL_userFull_layer98();
        }
        return null;
    }
}
