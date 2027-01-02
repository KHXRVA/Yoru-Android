// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;

final class TLGen_ChatFull_channelFull_layer231 extends TLGen_ChatFull_channelFull {
    public static final int constructor = 0xa04e8d3a;

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        flags = stream.readInt32(exception);
        can_view_participants = hasFlag(flags, FLAG_3);
        can_set_username = hasFlag(flags, FLAG_6);
        can_set_stickers = hasFlag(flags, FLAG_7);
        hidden_prehistory = hasFlag(flags, FLAG_10);
        can_set_location = hasFlag(flags, FLAG_16);
        has_scheduled = hasFlag(flags, FLAG_19);
        can_view_stats = hasFlag(flags, FLAG_20);
        blocked = hasFlag(flags, FLAG_22);
        flags2 = stream.readInt32(exception);
        flags2 &= ~FLAG_25;
        can_delete_channel = hasFlag(flags2, FLAG_0);
        antispam = hasFlag(flags2, FLAG_1);
        participants_hidden = hasFlag(flags2, FLAG_2);
        translations_disabled = hasFlag(flags2, FLAG_3);
        stories_pinned_available = hasFlag(flags2, FLAG_5);
        view_forum_as_messages = hasFlag(flags2, FLAG_6);
        restricted_sponsored = hasFlag(flags2, FLAG_11);
        can_view_revenue = hasFlag(flags2, FLAG_12);
        paid_media_allowed = hasFlag(flags2, FLAG_14);
        can_view_stars_revenue = hasFlag(flags2, FLAG_15);
        paid_reactions_available = hasFlag(flags2, FLAG_16);
        stargifts_available = hasFlag(flags2, FLAG_19);
        paid_messages_available = hasFlag(flags2, FLAG_20);
        has_welcome_messages = hasFlag(flags2, FLAG_24);
        id = stream.readInt64(exception);
        about = stream.readString(exception);
        if (hasFlag(flags, FLAG_0)) {
            participants_count = stream.readInt32(exception);
        }
        if (hasFlag(flags, FLAG_1)) {
            admins_count = stream.readInt32(exception);
        }
        if (hasFlag(flags, FLAG_2)) {
            kicked_count = stream.readInt32(exception);
            banned_count = stream.readInt32(exception);
        }
        if (hasFlag(flags, FLAG_13)) {
            online_count = stream.readInt32(exception);
        }
        read_inbox_max_id = stream.readInt32(exception);
        read_outbox_max_id = stream.readInt32(exception);
        unread_count = stream.readInt32(exception);
        chat_photo = TLRPC.Photo.TLdeserialize(stream, stream.readInt32(exception), exception);
        notify_settings = TLGen_PeerNotifySettings.TLdeserialize(stream, stream.readInt32(exception), exception);
        if (hasFlag(flags, FLAG_23)) {
            exported_invite = TLGen_ExportedChatInvite.TLdeserialize(stream, stream.readInt32(exception), exception);
        }
        bot_info = Vector.deserialize(stream, TLGen_BotInfo::TLdeserialize, exception);
        if (hasFlag(flags, FLAG_4)) {
            migrated_from_chat_id = stream.readInt64(exception);
            migrated_from_max_id = stream.readInt32(exception);
        }
        if (hasFlag(flags, FLAG_5)) {
            pinned_msg_id = stream.readInt32(exception);
        }
        if (hasFlag(flags, FLAG_8)) {
            stickerset = TLRPC.StickerSet.TLdeserialize(stream, stream.readInt32(exception), exception);
        }
        if (hasFlag(flags, FLAG_9)) {
            available_min_id = stream.readInt32(exception);
        }
        if (hasFlag(flags, FLAG_11)) {
            folder_id = stream.readInt32(exception);
        }
        if (hasFlag(flags, FLAG_14)) {
            linked_chat_id = stream.readInt64(exception);
        }
        if (hasFlag(flags, FLAG_15)) {
            location = TLGen_ChannelLocation.TLdeserialize(stream, stream.readInt32(exception), exception);
        }
        if (hasFlag(flags, FLAG_17)) {
            slowmode_seconds = stream.readInt32(exception);
        }
        if (hasFlag(flags, FLAG_18)) {
            slowmode_next_send_date = stream.readInt32(exception);
        }
        if (hasFlag(flags, FLAG_12)) {
            stats_dc = stream.readInt32(exception);
        }
        pts = stream.readInt32(exception);
        if (hasFlag(flags, FLAG_21)) {
            call = TLGen_InputGroupCall.TLdeserialize(stream, stream.readInt32(exception), exception);
        }
        if (hasFlag(flags, FLAG_24)) {
            ttl_period = stream.readInt32(exception);
        }
        if (hasFlag(flags, FLAG_25)) {
            pending_suggestions = Vector.deserializeString(stream, exception);
        }
        if (hasFlag(flags, FLAG_26)) {
            groupcall_default_join_as = TLGen_Peer.TLdeserialize(stream, stream.readInt32(exception), exception);
        }
        if (hasFlag(flags, FLAG_27)) {
            theme_emoticon = stream.readString(exception);
        }
        if (hasFlag(flags, FLAG_28)) {
            requests_pending = stream.readInt32(exception);
            recent_requesters = Vector.deserializeLong(stream, exception);
        }
        if (hasFlag(flags, FLAG_29)) {
            default_send_as = TLGen_Peer.TLdeserialize(stream, stream.readInt32(exception), exception);
        }
        if (hasFlag(flags, FLAG_30)) {
            available_reactions = TLGen_ChatReactions.TLdeserialize(stream, stream.readInt32(exception), exception);
        }
        if (hasFlag(flags2, FLAG_13)) {
            reactions_limit = stream.readInt32(exception);
        }
        if (hasFlag(flags2, FLAG_4)) {
            stories = TLGen_PeerStories.TLdeserialize(stream, stream.readInt32(exception), exception);
        }
        if (hasFlag(flags2, FLAG_7)) {
            wallpaper = TLGen_WallPaper.TLdeserialize(stream, stream.readInt32(exception), exception);
        }
        if (hasFlag(flags2, FLAG_8)) {
            boosts_applied = stream.readInt32(exception);
        }
        if (hasFlag(flags2, FLAG_9)) {
            boosts_unrestrict = stream.readInt32(exception);
        }
        if (hasFlag(flags2, FLAG_10)) {
            emojiset = TLRPC.StickerSet.TLdeserialize(stream, stream.readInt32(exception), exception);
        }
        if (hasFlag(flags2, FLAG_17)) {
            bot_verification = TLGen_BotVerification.TLdeserialize(stream, stream.readInt32(exception), exception);
        }
        if (hasFlag(flags2, FLAG_18)) {
            stargifts_count = stream.readInt32(exception);
        }
        if (hasFlag(flags2, FLAG_21)) {
            send_paid_messages_stars = stream.readInt64(exception);
        }
        if (hasFlag(flags2, FLAG_22)) {
            main_tab = TLGen_ProfileTab.TLdeserialize(stream, stream.readInt32(exception), exception);
        }
        if (hasFlag(flags2, FLAG_23)) {
            guard_bot_id = stream.readInt64(exception);
        }
    }
}
