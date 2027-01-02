// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;

final class TLGen_User_user_layer227 extends TLGen_User_user {
    public static final int constructor = 0x31774388;

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        flags = stream.readInt32(exception);
        self = hasFlag(flags, FLAG_10);
        contact = hasFlag(flags, FLAG_11);
        mutual_contact = hasFlag(flags, FLAG_12);
        deleted = hasFlag(flags, FLAG_13);
        bot = hasFlag(flags, FLAG_14);
        bot_chat_history = hasFlag(flags, FLAG_15);
        bot_nochats = hasFlag(flags, FLAG_16);
        verified = hasFlag(flags, FLAG_17);
        restricted = hasFlag(flags, FLAG_18);
        min = hasFlag(flags, FLAG_20);
        bot_inline_geo = hasFlag(flags, FLAG_21);
        support = hasFlag(flags, FLAG_23);
        scam = hasFlag(flags, FLAG_24);
        apply_min_photo = hasFlag(flags, FLAG_25);
        fake = hasFlag(flags, FLAG_26);
        bot_attach_menu = hasFlag(flags, FLAG_27);
        premium = hasFlag(flags, FLAG_28);
        attach_menu_enabled = hasFlag(flags, FLAG_29);
        flags2 = stream.readInt32(exception);
        flags2 &= ~(FLAG_21 | FLAG_22);
        bot_can_edit = hasFlag(flags2, FLAG_1);
        close_friend = hasFlag(flags2, FLAG_2);
        stories_hidden = hasFlag(flags2, FLAG_3);
        stories_unavailable = hasFlag(flags2, FLAG_4);
        contact_require_premium = hasFlag(flags2, FLAG_10);
        bot_business = hasFlag(flags2, FLAG_11);
        bot_has_main_app = hasFlag(flags2, FLAG_13);
        bot_forum_view = hasFlag(flags2, FLAG_16);
        bot_forum_can_manage_topics = hasFlag(flags2, FLAG_17);
        bot_can_manage_bots = hasFlag(flags2, FLAG_18);
        bot_guestchat = hasFlag(flags2, FLAG_19);
        bot_guard = hasFlag(flags2, FLAG_20);
        id = stream.readInt64(exception);
        if (hasFlag(flags, FLAG_0)) {
            access_hash = stream.readInt64(exception);
        }
        if (hasFlag(flags, FLAG_1)) {
            first_name = stream.readString(exception);
        }
        if (hasFlag(flags, FLAG_2)) {
            last_name = stream.readString(exception);
        }
        if (hasFlag(flags, FLAG_3)) {
            username = stream.readString(exception);
        }
        if (hasFlag(flags, FLAG_4)) {
            phone = stream.readString(exception);
        }
        if (hasFlag(flags, FLAG_5)) {
            photo = TLRPC.UserProfilePhoto.TLdeserialize(stream, stream.readInt32(exception), exception);
        }
        if (hasFlag(flags, FLAG_6)) {
            status = TLGen_UserStatus.TLdeserialize(stream, stream.readInt32(exception), exception);
        }
        if (hasFlag(flags, FLAG_14)) {
            bot_info_version = stream.readInt32(exception);
        }
        if (hasFlag(flags, FLAG_18)) {
            restriction_reason = Vector.deserialize(stream, TLGen_RestrictionReason::TLdeserialize, exception);
        }
        if (hasFlag(flags, FLAG_19)) {
            bot_inline_placeholder = stream.readString(exception);
        }
        if (hasFlag(flags, FLAG_22)) {
            lang_code = stream.readString(exception);
        }
        if (hasFlag(flags, FLAG_30)) {
            emoji_status = TLRPC.EmojiStatus.TLdeserialize(stream, stream.readInt32(exception), exception);
        }
        if (hasFlag(flags2, FLAG_0)) {
            usernames = Vector.deserialize(stream, TLGen_Username::TLdeserialize, exception);
        }
        if (hasFlag(flags2, FLAG_5)) {
            stories_max_id = TLGen_RecentStory.TLdeserialize(stream, stream.readInt32(exception), exception);
        }
        if (hasFlag(flags2, FLAG_8)) {
            color = TLRPC.PeerColor.TLdeserialize(stream, stream.readInt32(exception), exception);
        }
        if (hasFlag(flags2, FLAG_9)) {
            profile_color = TLRPC.PeerColor.TLdeserialize(stream, stream.readInt32(exception), exception);
        }
        if (hasFlag(flags2, FLAG_12)) {
            bot_active_users = stream.readInt32(exception);
        }
        if (hasFlag(flags2, FLAG_14)) {
            bot_verification_icon = stream.readInt64(exception);
        }
        if (hasFlag(flags2, FLAG_15)) {
            send_paid_messages_stars = stream.readInt64(exception);
        }
    }
}
