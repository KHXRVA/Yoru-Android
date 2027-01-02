// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;

public class TLGen_User_user extends TLGen_User {
    public static final int constructor = 0xb1b8cc83;

    public boolean restricted;
    public boolean attach_menu_enabled;
    public boolean bot_guestchat;
    public String lang_code;

    @Override
    public String getName() {
        return "user";
    }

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
        bot_forum_sidebar = hasFlag(flags2, FLAG_22);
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
        if (hasFlag(flags2, FLAG_21)) {
            linked_community_id = stream.readInt64(exception);
        }
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_10, self);
        flags = setFlag(flags, FLAG_11, contact);
        flags = setFlag(flags, FLAG_12, mutual_contact);
        flags = setFlag(flags, FLAG_13, deleted);
        flags = setFlag(flags, FLAG_14, bot);
        flags = setFlag(flags, FLAG_15, bot_chat_history);
        flags = setFlag(flags, FLAG_16, bot_nochats);
        flags = setFlag(flags, FLAG_17, verified);
        flags = setFlag(flags, FLAG_18, restricted);
        flags = setFlag(flags, FLAG_20, min);
        flags = setFlag(flags, FLAG_21, bot_inline_geo);
        flags = setFlag(flags, FLAG_23, support);
        flags = setFlag(flags, FLAG_24, scam);
        flags = setFlag(flags, FLAG_25, apply_min_photo);
        flags = setFlag(flags, FLAG_26, fake);
        flags = setFlag(flags, FLAG_27, bot_attach_menu);
        flags = setFlag(flags, FLAG_28, premium);
        flags = setFlag(flags, FLAG_29, attach_menu_enabled);
        flags = setFlag(flags, FLAG_3, username != null);
        flags = setFlag(flags, FLAG_19, bot_inline_placeholder != null);
        flags = setFlag(flags, FLAG_22, lang_code != null);
        stream.writeInt32(flags);
        flags2 = setFlag(flags2, FLAG_1, bot_can_edit);
        flags2 = setFlag(flags2, FLAG_2, close_friend);
        flags2 = setFlag(flags2, FLAG_3, stories_hidden);
        flags2 = setFlag(flags2, FLAG_4, stories_unavailable);
        flags2 = setFlag(flags2, FLAG_10, contact_require_premium);
        flags2 = setFlag(flags2, FLAG_11, bot_business);
        flags2 = setFlag(flags2, FLAG_13, bot_has_main_app);
        flags2 = setFlag(flags2, FLAG_16, bot_forum_view);
        flags2 = setFlag(flags2, FLAG_17, bot_forum_can_manage_topics);
        flags2 = setFlag(flags2, FLAG_18, bot_can_manage_bots);
        flags2 = setFlag(flags2, FLAG_19, bot_guestchat);
        flags2 = setFlag(flags2, FLAG_20, bot_guard);
        flags2 = setFlag(flags2, FLAG_22, bot_forum_sidebar);
        flags2 = setFlag(flags2, FLAG_8, color != null);
        flags2 = setFlag(flags2, FLAG_9, profile_color != null);
        stream.writeInt32(flags2);
        stream.writeInt64(id);
        if (hasFlag(flags, FLAG_0)) {
            stream.writeInt64(access_hash);
        }
        if (hasFlag(flags, FLAG_1)) {
            stream.writeString(first_name);
        }
        if (hasFlag(flags, FLAG_2)) {
            stream.writeString(last_name);
        }
        if (hasFlag(flags, FLAG_3)) {
            stream.writeString(username);
        }
        if (hasFlag(flags, FLAG_4)) {
            stream.writeString(phone);
        }
        if (hasFlag(flags, FLAG_5)) {
            photo.serializeToStream(stream);
        }
        if (hasFlag(flags, FLAG_6)) {
            status.serializeToStream(stream);
        }
        if (hasFlag(flags, FLAG_14)) {
            stream.writeInt32(bot_info_version);
        }
        if (hasFlag(flags, FLAG_18)) {
            Vector.serialize(stream, restriction_reason);
        }
        if (hasFlag(flags, FLAG_19)) {
            stream.writeString(bot_inline_placeholder);
        }
        if (hasFlag(flags, FLAG_22)) {
            stream.writeString(lang_code);
        }
        if (hasFlag(flags, FLAG_30)) {
            emoji_status.serializeToStream(stream);
        }
        if (hasFlag(flags2, FLAG_0)) {
            Vector.serialize(stream, usernames);
        }
        if (hasFlag(flags2, FLAG_5)) {
            stories_max_id.serializeToStream(stream);
        }
        if (hasFlag(flags2, FLAG_8)) {
            color.serializeToStream(stream);
        }
        if (hasFlag(flags2, FLAG_9)) {
            profile_color.serializeToStream(stream);
        }
        if (hasFlag(flags2, FLAG_12)) {
            stream.writeInt32(bot_active_users);
        }
        if (hasFlag(flags2, FLAG_14)) {
            stream.writeInt64(bot_verification_icon);
        }
        if (hasFlag(flags2, FLAG_15)) {
            stream.writeInt64(send_paid_messages_stars);
        }
        if (hasFlag(flags2, FLAG_21)) {
            stream.writeInt64(linked_community_id);
        }
    }
}
