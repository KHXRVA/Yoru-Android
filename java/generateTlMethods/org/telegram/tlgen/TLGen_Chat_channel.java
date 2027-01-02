// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;

public class TLGen_Chat_channel extends TLGen_Chat {
    public static final int constructor = 0x7ad15240;

    public int subscription_until_date;

    @Override
    public String getName() {
        return "channel";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        flags = stream.readInt32(exception);
        creator = hasFlag(flags, FLAG_0);
        left = hasFlag(flags, FLAG_2);
        broadcast = hasFlag(flags, FLAG_5);
        verified = hasFlag(flags, FLAG_7);
        megagroup = hasFlag(flags, FLAG_8);
        restricted = hasFlag(flags, FLAG_9);
        signatures = hasFlag(flags, FLAG_11);
        min = hasFlag(flags, FLAG_12);
        scam = hasFlag(flags, FLAG_19);
        has_link = hasFlag(flags, FLAG_20);
        has_geo = hasFlag(flags, FLAG_21);
        slowmode_enabled = hasFlag(flags, FLAG_22);
        call_active = hasFlag(flags, FLAG_23);
        call_not_empty = hasFlag(flags, FLAG_24);
        fake = hasFlag(flags, FLAG_25);
        gigagroup = hasFlag(flags, FLAG_26);
        noforwards = hasFlag(flags, FLAG_27);
        join_to_send = hasFlag(flags, FLAG_28);
        join_request = hasFlag(flags, FLAG_29);
        forum = hasFlag(flags, FLAG_30);
        flags2 = stream.readInt32(exception);
        stories_hidden = hasFlag(flags2, FLAG_1);
        stories_hidden_min = hasFlag(flags2, FLAG_2);
        stories_unavailable = hasFlag(flags2, FLAG_3);
        signature_profiles = hasFlag(flags2, FLAG_12);
        autotranslation = hasFlag(flags2, FLAG_15);
        broadcast_messages_allowed = hasFlag(flags2, FLAG_16);
        monoforum = hasFlag(flags2, FLAG_17);
        forum_tabs = hasFlag(flags2, FLAG_19);
        in_news = hasFlag(flags2, FLAG_21);
        forum_sidebar = hasFlag(flags2, FLAG_23);
        id = stream.readInt64(exception);
        if (hasFlag(flags, FLAG_13)) {
            access_hash = stream.readInt64(exception);
        }
        title = stream.readString(exception);
        if (hasFlag(flags, FLAG_6)) {
            username = stream.readString(exception);
        }
        photo = TLRPC.ChatPhoto.TLdeserialize(stream, stream.readInt32(exception), exception);
        date = stream.readInt32(exception);
        if (hasFlag(flags, FLAG_9)) {
            restriction_reason = Vector.deserialize(stream, TLGen_RestrictionReason::TLdeserialize, exception);
        }
        if (hasFlag(flags, FLAG_14)) {
            admin_rights = TLRPC.TL_chatAdminRights.TLdeserialize(stream, stream.readInt32(exception), exception);
        }
        if (hasFlag(flags, FLAG_15)) {
            banned_rights = TLRPC.TL_chatBannedRights.TLdeserialize(stream, stream.readInt32(exception), exception);
        }
        if (hasFlag(flags, FLAG_18)) {
            default_banned_rights = TLRPC.TL_chatBannedRights.TLdeserialize(stream, stream.readInt32(exception), exception);
        }
        if (hasFlag(flags, FLAG_17)) {
            participants_count = stream.readInt32(exception);
        }
        if (hasFlag(flags2, FLAG_0)) {
            usernames = Vector.deserialize(stream, TLGen_Username::TLdeserialize, exception);
        }
        if (hasFlag(flags2, FLAG_4)) {
            stories_max_id = TLGen_RecentStory.TLdeserialize(stream, stream.readInt32(exception), exception);
        }
        if (hasFlag(flags2, FLAG_7)) {
            color = TLRPC.PeerColor.TLdeserialize(stream, stream.readInt32(exception), exception);
        }
        if (hasFlag(flags2, FLAG_8)) {
            profile_color = TLRPC.PeerColor.TLdeserialize(stream, stream.readInt32(exception), exception);
        }
        if (hasFlag(flags2, FLAG_9)) {
            emoji_status = TLRPC.EmojiStatus.TLdeserialize(stream, stream.readInt32(exception), exception);
        }
        if (hasFlag(flags2, FLAG_10)) {
            level = stream.readInt32(exception);
        }
        if (hasFlag(flags2, FLAG_11)) {
            subscription_until_date = stream.readInt32(exception);
        }
        if (hasFlag(flags2, FLAG_13)) {
            bot_verification_icon = stream.readInt64(exception);
        }
        if (hasFlag(flags2, FLAG_14)) {
            send_paid_messages_stars = stream.readInt64(exception);
        }
        if (hasFlag(flags2, FLAG_18)) {
            linked_monoforum_id = stream.readInt64(exception);
        }
        if (hasFlag(flags2, FLAG_20)) {
            linked_community_id = stream.readInt64(exception);
        }
        if (hasFlag(flags2, FLAG_22)) {
            pinned_msg_id = stream.readInt32(exception);
        }
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_0, creator);
        flags = setFlag(flags, FLAG_2, left);
        flags = setFlag(flags, FLAG_5, broadcast);
        flags = setFlag(flags, FLAG_7, verified);
        flags = setFlag(flags, FLAG_8, megagroup);
        flags = setFlag(flags, FLAG_9, restricted);
        flags = setFlag(flags, FLAG_11, signatures);
        flags = setFlag(flags, FLAG_12, min);
        flags = setFlag(flags, FLAG_19, scam);
        flags = setFlag(flags, FLAG_20, has_link);
        flags = setFlag(flags, FLAG_21, has_geo);
        flags = setFlag(flags, FLAG_22, slowmode_enabled);
        flags = setFlag(flags, FLAG_23, call_active);
        flags = setFlag(flags, FLAG_24, call_not_empty);
        flags = setFlag(flags, FLAG_25, fake);
        flags = setFlag(flags, FLAG_26, gigagroup);
        flags = setFlag(flags, FLAG_27, noforwards);
        flags = setFlag(flags, FLAG_28, join_to_send);
        flags = setFlag(flags, FLAG_29, join_request);
        flags = setFlag(flags, FLAG_30, forum);
        stream.writeInt32(flags);
        flags2 = setFlag(flags2, FLAG_1, stories_hidden);
        flags2 = setFlag(flags2, FLAG_2, stories_hidden_min);
        flags2 = setFlag(flags2, FLAG_3, stories_unavailable);
        flags2 = setFlag(flags2, FLAG_12, signature_profiles);
        flags2 = setFlag(flags2, FLAG_15, autotranslation);
        flags2 = setFlag(flags2, FLAG_16, broadcast_messages_allowed);
        flags2 = setFlag(flags2, FLAG_17, monoforum);
        flags2 = setFlag(flags2, FLAG_19, forum_tabs);
        flags2 = setFlag(flags2, FLAG_21, in_news);
        flags2 = setFlag(flags2, FLAG_23, forum_sidebar);
        stream.writeInt32(flags2);
        stream.writeInt64(id);
        if (hasFlag(flags, FLAG_13)) {
            stream.writeInt64(access_hash);
        }
        stream.writeString(title);
        if (hasFlag(flags, FLAG_6)) {
            stream.writeString(username);
        }
        photo.serializeToStream(stream);
        stream.writeInt32(date);
        if (hasFlag(flags, FLAG_9)) {
            Vector.serialize(stream, restriction_reason);
        }
        if (hasFlag(flags, FLAG_14)) {
            admin_rights.serializeToStream(stream);
        }
        if (hasFlag(flags, FLAG_15)) {
            banned_rights.serializeToStream(stream);
        }
        if (hasFlag(flags, FLAG_18)) {
            default_banned_rights.serializeToStream(stream);
        }
        if (hasFlag(flags, FLAG_17)) {
            stream.writeInt32(participants_count);
        }
        if (hasFlag(flags2, FLAG_0)) {
            Vector.serialize(stream, usernames);
        }
        if (hasFlag(flags2, FLAG_4)) {
            stories_max_id.serializeToStream(stream);
        }
        if (hasFlag(flags2, FLAG_7)) {
            color.serializeToStream(stream);
        }
        if (hasFlag(flags2, FLAG_8)) {
            profile_color.serializeToStream(stream);
        }
        if (hasFlag(flags2, FLAG_9)) {
            emoji_status.serializeToStream(stream);
        }
        if (hasFlag(flags2, FLAG_10)) {
            stream.writeInt32(level);
        }
        if (hasFlag(flags2, FLAG_11)) {
            stream.writeInt32(subscription_until_date);
        }
        if (hasFlag(flags2, FLAG_13)) {
            stream.writeInt64(bot_verification_icon);
        }
        if (hasFlag(flags2, FLAG_14)) {
            stream.writeInt64(send_paid_messages_stars);
        }
        if (hasFlag(flags2, FLAG_18)) {
            stream.writeInt64(linked_monoforum_id);
        }
        if (hasFlag(flags2, FLAG_20)) {
            stream.writeInt64(linked_community_id);
        }
        if (hasFlag(flags2, FLAG_22)) {
            stream.writeInt32(pinned_msg_id);
        }
    }
}
