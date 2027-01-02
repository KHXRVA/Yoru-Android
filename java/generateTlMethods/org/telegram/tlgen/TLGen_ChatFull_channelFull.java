// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;

public class TLGen_ChatFull_channelFull extends TLGen_ChatFull {
    public static final int constructor = 0xc4c4dd40;

    @Override
    public String getName() {
        return "channelFull";
    }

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
        if (hasFlag(flags2, FLAG_25)) {
            share_theme = TLGen_ShareTheme.TLdeserialize(stream, stream.readInt32(exception), exception);
        }
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_3, can_view_participants);
        flags = setFlag(flags, FLAG_6, can_set_username);
        flags = setFlag(flags, FLAG_7, can_set_stickers);
        flags = setFlag(flags, FLAG_10, hidden_prehistory);
        flags = setFlag(flags, FLAG_16, can_set_location);
        flags = setFlag(flags, FLAG_19, has_scheduled);
        flags = setFlag(flags, FLAG_20, can_view_stats);
        flags = setFlag(flags, FLAG_22, blocked);
        stream.writeInt32(flags);
        flags2 = setFlag(flags2, FLAG_0, can_delete_channel);
        flags2 = setFlag(flags2, FLAG_1, antispam);
        flags2 = setFlag(flags2, FLAG_2, participants_hidden);
        flags2 = setFlag(flags2, FLAG_3, translations_disabled);
        flags2 = setFlag(flags2, FLAG_5, stories_pinned_available);
        flags2 = setFlag(flags2, FLAG_6, view_forum_as_messages);
        flags2 = setFlag(flags2, FLAG_11, restricted_sponsored);
        flags2 = setFlag(flags2, FLAG_12, can_view_revenue);
        flags2 = setFlag(flags2, FLAG_14, paid_media_allowed);
        flags2 = setFlag(flags2, FLAG_15, can_view_stars_revenue);
        flags2 = setFlag(flags2, FLAG_16, paid_reactions_available);
        flags2 = setFlag(flags2, FLAG_19, stargifts_available);
        flags2 = setFlag(flags2, FLAG_20, paid_messages_available);
        flags2 = setFlag(flags2, FLAG_24, has_welcome_messages);
        flags2 = setFlag(flags2, FLAG_22, main_tab != null);
        flags2 = setFlag(flags2, FLAG_25, share_theme != null);
        stream.writeInt32(flags2);
        stream.writeInt64(id);
        stream.writeString(about);
        if (hasFlag(flags, FLAG_0)) {
            stream.writeInt32(participants_count);
        }
        if (hasFlag(flags, FLAG_1)) {
            stream.writeInt32(admins_count);
        }
        if (hasFlag(flags, FLAG_2)) {
            stream.writeInt32(kicked_count);
            stream.writeInt32(banned_count);
        }
        if (hasFlag(flags, FLAG_13)) {
            stream.writeInt32(online_count);
        }
        stream.writeInt32(read_inbox_max_id);
        stream.writeInt32(read_outbox_max_id);
        stream.writeInt32(unread_count);
        chat_photo.serializeToStream(stream);
        notify_settings.serializeToStream(stream);
        if (hasFlag(flags, FLAG_23)) {
            exported_invite.serializeToStream(stream);
        }
        Vector.serialize(stream, bot_info);
        if (hasFlag(flags, FLAG_4)) {
            stream.writeInt64(migrated_from_chat_id);
            stream.writeInt32(migrated_from_max_id);
        }
        if (hasFlag(flags, FLAG_5)) {
            stream.writeInt32(pinned_msg_id);
        }
        if (hasFlag(flags, FLAG_8)) {
            stickerset.serializeToStream(stream);
        }
        if (hasFlag(flags, FLAG_9)) {
            stream.writeInt32(available_min_id);
        }
        if (hasFlag(flags, FLAG_11)) {
            stream.writeInt32(folder_id);
        }
        if (hasFlag(flags, FLAG_14)) {
            stream.writeInt64(linked_chat_id);
        }
        if (hasFlag(flags, FLAG_15)) {
            location.serializeToStream(stream);
        }
        if (hasFlag(flags, FLAG_17)) {
            stream.writeInt32(slowmode_seconds);
        }
        if (hasFlag(flags, FLAG_18)) {
            stream.writeInt32(slowmode_next_send_date);
        }
        if (hasFlag(flags, FLAG_12)) {
            stream.writeInt32(stats_dc);
        }
        stream.writeInt32(pts);
        if (hasFlag(flags, FLAG_21)) {
            call.serializeToStream(stream);
        }
        if (hasFlag(flags, FLAG_24)) {
            stream.writeInt32(ttl_period);
        }
        if (hasFlag(flags, FLAG_25)) {
            Vector.serializeString(stream, pending_suggestions);
        }
        if (hasFlag(flags, FLAG_26)) {
            groupcall_default_join_as.serializeToStream(stream);
        }
        if (hasFlag(flags, FLAG_27)) {
            stream.writeString(theme_emoticon);
        }
        if (hasFlag(flags, FLAG_28)) {
            stream.writeInt32(requests_pending);
            Vector.serializeLong(stream, recent_requesters);
        }
        if (hasFlag(flags, FLAG_29)) {
            default_send_as.serializeToStream(stream);
        }
        if (hasFlag(flags, FLAG_30)) {
            available_reactions.serializeToStream(stream);
        }
        if (hasFlag(flags2, FLAG_13)) {
            stream.writeInt32(reactions_limit);
        }
        if (hasFlag(flags2, FLAG_4)) {
            stories.serializeToStream(stream);
        }
        if (hasFlag(flags2, FLAG_7)) {
            wallpaper.serializeToStream(stream);
        }
        if (hasFlag(flags2, FLAG_8)) {
            stream.writeInt32(boosts_applied);
        }
        if (hasFlag(flags2, FLAG_9)) {
            stream.writeInt32(boosts_unrestrict);
        }
        if (hasFlag(flags2, FLAG_10)) {
            emojiset.serializeToStream(stream);
        }
        if (hasFlag(flags2, FLAG_17)) {
            bot_verification.serializeToStream(stream);
        }
        if (hasFlag(flags2, FLAG_18)) {
            stream.writeInt32(stargifts_count);
        }
        if (hasFlag(flags2, FLAG_21)) {
            stream.writeInt64(send_paid_messages_stars);
        }
        if (hasFlag(flags2, FLAG_22)) {
            main_tab.serializeToStream(stream);
        }
        if (hasFlag(flags2, FLAG_23)) {
            stream.writeInt64(guard_bot_id);
        }
        if (hasFlag(flags2, FLAG_25)) {
            share_theme.serializeToStream(stream);
        }
    }
}
