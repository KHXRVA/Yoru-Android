// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_wallet;

public class TLGen_UserFull_userFull extends TLGen_UserFull {
    public static final int constructor = 0x12c774ad;

    @Override
    public String getName() {
        return "userFull";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        flags = stream.readInt32(exception);
        blocked = hasFlag(flags, FLAG_0);
        phone_calls_available = hasFlag(flags, FLAG_4);
        phone_calls_private = hasFlag(flags, FLAG_5);
        can_pin_message = hasFlag(flags, FLAG_7);
        has_scheduled = hasFlag(flags, FLAG_12);
        video_calls_available = hasFlag(flags, FLAG_13);
        voice_messages_forbidden = hasFlag(flags, FLAG_20);
        translations_disabled = hasFlag(flags, FLAG_23);
        stories_pinned_available = hasFlag(flags, FLAG_26);
        blocked_my_stories_from = hasFlag(flags, FLAG_27);
        wallpaper_overridden = hasFlag(flags, FLAG_28);
        contact_require_premium = hasFlag(flags, FLAG_29);
        read_dates_private = hasFlag(flags, FLAG_30);
        flags2 = stream.readInt32(exception);
        sponsored_enabled = hasFlag(flags2, FLAG_7);
        can_view_revenue = hasFlag(flags2, FLAG_9);
        bot_can_manage_emoji_status = hasFlag(flags2, FLAG_10);
        display_gifts_button = hasFlag(flags2, FLAG_16);
        noforwards_my_enabled = hasFlag(flags2, FLAG_23);
        noforwards_peer_enabled = hasFlag(flags2, FLAG_24);
        unofficial_security_risk = hasFlag(flags2, FLAG_26);
        id = stream.readInt64(exception);
        if (hasFlag(flags, FLAG_1)) {
            about = stream.readString(exception);
        }
        settings = TLGen_PeerSettings.TLdeserialize(stream, stream.readInt32(exception), exception);
        if (hasFlag(flags, FLAG_21)) {
            personal_photo = TLRPC.Photo.TLdeserialize(stream, stream.readInt32(exception), exception);
        }
        if (hasFlag(flags, FLAG_2)) {
            profile_photo = TLRPC.Photo.TLdeserialize(stream, stream.readInt32(exception), exception);
        }
        if (hasFlag(flags, FLAG_22)) {
            fallback_photo = TLRPC.Photo.TLdeserialize(stream, stream.readInt32(exception), exception);
        }
        notify_settings = TLGen_PeerNotifySettings.TLdeserialize(stream, stream.readInt32(exception), exception);
        if (hasFlag(flags, FLAG_3)) {
            bot_info = TLGen_BotInfo.TLdeserialize(stream, stream.readInt32(exception), exception);
        }
        if (hasFlag(flags, FLAG_6)) {
            pinned_msg_id = stream.readInt32(exception);
        }
        common_chats_count = stream.readInt32(exception);
        if (hasFlag(flags, FLAG_11)) {
            folder_id = stream.readInt32(exception);
        }
        if (hasFlag(flags, FLAG_14)) {
            ttl_period = stream.readInt32(exception);
        }
        if (hasFlag(flags, FLAG_15)) {
            theme = TLGen_ChatTheme.TLdeserialize(stream, stream.readInt32(exception), exception);
        }
        if (hasFlag(flags, FLAG_16)) {
            private_forward_name = stream.readString(exception);
        }
        if (hasFlag(flags, FLAG_17)) {
            bot_group_admin_rights = TLRPC.TL_chatAdminRights.TLdeserialize(stream, stream.readInt32(exception), exception);
        }
        if (hasFlag(flags, FLAG_18)) {
            bot_broadcast_admin_rights = TLRPC.TL_chatAdminRights.TLdeserialize(stream, stream.readInt32(exception), exception);
        }
        if (hasFlag(flags, FLAG_24)) {
            wallpaper = TLGen_WallPaper.TLdeserialize(stream, stream.readInt32(exception), exception);
        }
        if (hasFlag(flags, FLAG_25)) {
            stories = TLGen_PeerStories.TLdeserialize(stream, stream.readInt32(exception), exception);
        }
        if (hasFlag(flags2, FLAG_0)) {
            business_work_hours = TLGen_BusinessWorkHours.TLdeserialize(stream, stream.readInt32(exception), exception);
        }
        if (hasFlag(flags2, FLAG_1)) {
            business_location = TLGen_BusinessLocation.TLdeserialize(stream, stream.readInt32(exception), exception);
        }
        if (hasFlag(flags2, FLAG_2)) {
            business_greeting_message = TLGen_BusinessGreetingMessage.TLdeserialize(stream, stream.readInt32(exception), exception);
        }
        if (hasFlag(flags2, FLAG_3)) {
            business_away_message = TLGen_BusinessAwayMessage.TLdeserialize(stream, stream.readInt32(exception), exception);
        }
        if (hasFlag(flags2, FLAG_4)) {
            business_intro = TLGen_BusinessIntro.TLdeserialize(stream, stream.readInt32(exception), exception);
        }
        if (hasFlag(flags2, FLAG_5)) {
            birthday = TLGen_Birthday.TLdeserialize(stream, stream.readInt32(exception), exception);
        }
        if (hasFlag(flags2, FLAG_6)) {
            personal_channel_id = stream.readInt64(exception);
            personal_channel_message = stream.readInt32(exception);
        }
        if (hasFlag(flags2, FLAG_8)) {
            stargifts_count = stream.readInt32(exception);
        }
        if (hasFlag(flags2, FLAG_11)) {
            starref_program = TLGen_StarRefProgram.TLdeserialize(stream, stream.readInt32(exception), exception);
        }
        if (hasFlag(flags2, FLAG_12)) {
            bot_verification = TLGen_BotVerification.TLdeserialize(stream, stream.readInt32(exception), exception);
        }
        if (hasFlag(flags2, FLAG_14)) {
            send_paid_messages_stars = stream.readInt64(exception);
        }
        if (hasFlag(flags2, FLAG_15)) {
            disallowed_stargifts = TLGen_DisallowedGiftsSettings.TLdeserialize(stream, stream.readInt32(exception), exception);
        }
        if (hasFlag(flags2, FLAG_17)) {
            stars_rating = TLGen_StarsRating.TLdeserialize(stream, stream.readInt32(exception), exception);
        }
        if (hasFlag(flags2, FLAG_18)) {
            stars_my_pending_rating = TLGen_StarsRating.TLdeserialize(stream, stream.readInt32(exception), exception);
            stars_my_pending_rating_date = stream.readInt32(exception);
        }
        if (hasFlag(flags2, FLAG_20)) {
            main_tab = TLGen_ProfileTab.TLdeserialize(stream, stream.readInt32(exception), exception);
        }
        if (hasFlag(flags2, FLAG_21)) {
            saved_music = TLRPC.Document.TLdeserialize(stream, stream.readInt32(exception), exception);
        }
        if (hasFlag(flags2, FLAG_22)) {
            note = TLRPC.TL_textWithEntities.TLdeserialize(stream, stream.readInt32(exception), exception);
        }
        if (hasFlag(flags2, FLAG_25)) {
            bot_manager_id = stream.readInt64(exception);
        }
        if (hasFlag(flags2, FLAG_19)) {
            wallet_card = TL_wallet.card.TLdeserialize(stream, stream.readInt32(exception), exception);
        }
        if (hasFlag(flags2, FLAG_27)) {
            share_theme = TLGen_ShareTheme.TLdeserialize(stream, stream.readInt32(exception), exception);
        }
        if (hasFlag(flags2, FLAG_28)) {
            bot_profile_widget = TLGen_BotProfileWidget.TLdeserialize(stream, stream.readInt32(exception), exception);
        }
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_0, blocked);
        flags = setFlag(flags, FLAG_4, phone_calls_available);
        flags = setFlag(flags, FLAG_5, phone_calls_private);
        flags = setFlag(flags, FLAG_7, can_pin_message);
        flags = setFlag(flags, FLAG_12, has_scheduled);
        flags = setFlag(flags, FLAG_13, video_calls_available);
        flags = setFlag(flags, FLAG_20, voice_messages_forbidden);
        flags = setFlag(flags, FLAG_23, translations_disabled);
        flags = setFlag(flags, FLAG_26, stories_pinned_available);
        flags = setFlag(flags, FLAG_27, blocked_my_stories_from);
        flags = setFlag(flags, FLAG_28, wallpaper_overridden);
        flags = setFlag(flags, FLAG_29, contact_require_premium);
        flags = setFlag(flags, FLAG_30, read_dates_private);
        flags = setFlag(flags, FLAG_15, theme != null);
        stream.writeInt32(flags);
        flags2 = setFlag(flags2, FLAG_7, sponsored_enabled);
        flags2 = setFlag(flags2, FLAG_9, can_view_revenue);
        flags2 = setFlag(flags2, FLAG_10, bot_can_manage_emoji_status);
        flags2 = setFlag(flags2, FLAG_16, display_gifts_button);
        flags2 = setFlag(flags2, FLAG_23, noforwards_my_enabled);
        flags2 = setFlag(flags2, FLAG_24, noforwards_peer_enabled);
        flags2 = setFlag(flags2, FLAG_26, unofficial_security_risk);
        flags2 = setFlag(flags2, FLAG_17, stars_rating != null);
        flags2 = setFlag(flags2, FLAG_18, stars_my_pending_rating != null);
        flags2 = setFlag(flags2, FLAG_20, main_tab != null);
        flags2 = setFlag(flags2, FLAG_19, wallet_card != null);
        flags2 = setFlag(flags2, FLAG_27, share_theme != null);
        flags2 = setFlag(flags2, FLAG_28, bot_profile_widget != null);
        stream.writeInt32(flags2);
        stream.writeInt64(id);
        if (hasFlag(flags, FLAG_1)) {
            stream.writeString(about);
        }
        settings.serializeToStream(stream);
        if (hasFlag(flags, FLAG_21)) {
            personal_photo.serializeToStream(stream);
        }
        if (hasFlag(flags, FLAG_2)) {
            profile_photo.serializeToStream(stream);
        }
        if (hasFlag(flags, FLAG_22)) {
            fallback_photo.serializeToStream(stream);
        }
        notify_settings.serializeToStream(stream);
        if (hasFlag(flags, FLAG_3)) {
            bot_info.serializeToStream(stream);
        }
        if (hasFlag(flags, FLAG_6)) {
            stream.writeInt32(pinned_msg_id);
        }
        stream.writeInt32(common_chats_count);
        if (hasFlag(flags, FLAG_11)) {
            stream.writeInt32(folder_id);
        }
        if (hasFlag(flags, FLAG_14)) {
            stream.writeInt32(ttl_period);
        }
        if (hasFlag(flags, FLAG_15)) {
            theme.serializeToStream(stream);
        }
        if (hasFlag(flags, FLAG_16)) {
            stream.writeString(private_forward_name);
        }
        if (hasFlag(flags, FLAG_17)) {
            bot_group_admin_rights.serializeToStream(stream);
        }
        if (hasFlag(flags, FLAG_18)) {
            bot_broadcast_admin_rights.serializeToStream(stream);
        }
        if (hasFlag(flags, FLAG_24)) {
            wallpaper.serializeToStream(stream);
        }
        if (hasFlag(flags, FLAG_25)) {
            stories.serializeToStream(stream);
        }
        if (hasFlag(flags2, FLAG_0)) {
            business_work_hours.serializeToStream(stream);
        }
        if (hasFlag(flags2, FLAG_1)) {
            business_location.serializeToStream(stream);
        }
        if (hasFlag(flags2, FLAG_2)) {
            business_greeting_message.serializeToStream(stream);
        }
        if (hasFlag(flags2, FLAG_3)) {
            business_away_message.serializeToStream(stream);
        }
        if (hasFlag(flags2, FLAG_4)) {
            business_intro.serializeToStream(stream);
        }
        if (hasFlag(flags2, FLAG_5)) {
            birthday.serializeToStream(stream);
        }
        if (hasFlag(flags2, FLAG_6)) {
            stream.writeInt64(personal_channel_id);
            stream.writeInt32(personal_channel_message);
        }
        if (hasFlag(flags2, FLAG_8)) {
            stream.writeInt32(stargifts_count);
        }
        if (hasFlag(flags2, FLAG_11)) {
            starref_program.serializeToStream(stream);
        }
        if (hasFlag(flags2, FLAG_12)) {
            bot_verification.serializeToStream(stream);
        }
        if (hasFlag(flags2, FLAG_14)) {
            stream.writeInt64(send_paid_messages_stars);
        }
        if (hasFlag(flags2, FLAG_15)) {
            disallowed_stargifts.serializeToStream(stream);
        }
        if (hasFlag(flags2, FLAG_17)) {
            stars_rating.serializeToStream(stream);
        }
        if (hasFlag(flags2, FLAG_18)) {
            stars_my_pending_rating.serializeToStream(stream);
            stream.writeInt32(stars_my_pending_rating_date);
        }
        if (hasFlag(flags2, FLAG_20)) {
            main_tab.serializeToStream(stream);
        }
        if (hasFlag(flags2, FLAG_21)) {
            saved_music.serializeToStream(stream);
        }
        if (hasFlag(flags2, FLAG_22)) {
            note.serializeToStream(stream);
        }
        if (hasFlag(flags2, FLAG_25)) {
            stream.writeInt64(bot_manager_id);
        }
        if (hasFlag(flags2, FLAG_19)) {
            wallet_card.serializeToStream(stream);
        }
        if (hasFlag(flags2, FLAG_27)) {
            share_theme.serializeToStream(stream);
        }
        if (hasFlag(flags2, FLAG_28)) {
            bot_profile_widget.serializeToStream(stream);
        }
    }
}
