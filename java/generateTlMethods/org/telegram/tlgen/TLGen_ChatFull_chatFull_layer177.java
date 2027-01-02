// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;

final class TLGen_ChatFull_chatFull_layer177 extends TLGen_ChatFull_chatFull {
    public static final int constructor = 0xc9d31138;

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        flags = stream.readInt32(exception);
        flags &= ~(FLAG_20 | FLAG_21);
        can_set_username = hasFlag(flags, FLAG_7);
        has_scheduled = hasFlag(flags, FLAG_8);
        translations_disabled = hasFlag(flags, FLAG_19);
        id = stream.readInt64(exception);
        about = stream.readString(exception);
        participants = TLGen_ChatParticipants.TLdeserialize(stream, stream.readInt32(exception), exception);
        if (hasFlag(flags, FLAG_2)) {
            chat_photo = TLRPC.Photo.TLdeserialize(stream, stream.readInt32(exception), exception);
        }
        notify_settings = TLGen_PeerNotifySettings.TLdeserialize(stream, stream.readInt32(exception), exception);
        if (hasFlag(flags, FLAG_13)) {
            exported_invite = TLGen_ExportedChatInvite.TLdeserialize(stream, stream.readInt32(exception), exception);
        }
        if (hasFlag(flags, FLAG_3)) {
            bot_info = Vector.deserialize(stream, TLGen_BotInfo::TLdeserialize, exception);
        }
        if (hasFlag(flags, FLAG_6)) {
            pinned_msg_id = stream.readInt32(exception);
        }
        if (hasFlag(flags, FLAG_11)) {
            folder_id = stream.readInt32(exception);
        }
        if (hasFlag(flags, FLAG_12)) {
            call = TLGen_InputGroupCall.TLdeserialize(stream, stream.readInt32(exception), exception);
        }
        if (hasFlag(flags, FLAG_14)) {
            ttl_period = stream.readInt32(exception);
        }
        if (hasFlag(flags, FLAG_15)) {
            groupcall_default_join_as = TLGen_Peer.TLdeserialize(stream, stream.readInt32(exception), exception);
        }
        if (hasFlag(flags, FLAG_16)) {
            theme_emoticon = stream.readString(exception);
        }
        if (hasFlag(flags, FLAG_17)) {
            requests_pending = stream.readInt32(exception);
            recent_requesters = Vector.deserializeLong(stream, exception);
        }
        if (hasFlag(flags, FLAG_18)) {
            available_reactions = TLGen_ChatReactions.TLdeserialize(stream, stream.readInt32(exception), exception);
        }
    }
}
