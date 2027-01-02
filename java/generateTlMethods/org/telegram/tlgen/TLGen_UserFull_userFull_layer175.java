// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.messenger.utils.tlutils.TLChatThemeHelper;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;

final class TLGen_UserFull_userFull_layer175 extends TLGen_UserFull_userFull {
    public static final int constructor = 0xb9b12c6c;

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
            theme = TLChatThemeHelper.ofEmoticon(stream.readString(exception));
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
        if (hasFlag(flags, FLAG_19)) {
            Vector.deserialize(stream, TLRPC.TL_premiumGiftOption::TLdeserialize, exception);
            flags &= ~FLAG_19;
        }
        if (hasFlag(flags, FLAG_24)) {
            wallpaper = TLGen_WallPaper.TLdeserialize(stream, stream.readInt32(exception), exception);
        }
        if (hasFlag(flags, FLAG_25)) {
            stories = TLGen_PeerStories.TLdeserialize(stream, stream.readInt32(exception), exception);
        }
    }
}
