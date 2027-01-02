// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;

final class TLGen_Chat_channel_layer231 extends TLGen_Chat_channel {
    public static final int constructor = 0xd49f34c6;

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
        flags2 &= ~(FLAG_21 | FLAG_22 | FLAG_23);
        stories_hidden = hasFlag(flags2, FLAG_1);
        stories_hidden_min = hasFlag(flags2, FLAG_2);
        stories_unavailable = hasFlag(flags2, FLAG_3);
        signature_profiles = hasFlag(flags2, FLAG_12);
        autotranslation = hasFlag(flags2, FLAG_15);
        broadcast_messages_allowed = hasFlag(flags2, FLAG_16);
        monoforum = hasFlag(flags2, FLAG_17);
        forum_tabs = hasFlag(flags2, FLAG_19);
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
    }
}
