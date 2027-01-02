// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;

public class TLGen_ChatFull_chatFull extends TLGen_ChatFull {
    public static final int constructor = 0x2633421b;

    @Override
    public String getName() {
        return "chatFull";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        flags = stream.readInt32(exception);
        can_set_username = hasFlag(flags, FLAG_7);
        has_scheduled = hasFlag(flags, FLAG_8);
        translations_disabled = hasFlag(flags, FLAG_19);
        has_welcome_messages = hasFlag(flags, FLAG_21);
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
        if (hasFlag(flags, FLAG_20)) {
            reactions_limit = stream.readInt32(exception);
        }
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_7, can_set_username);
        flags = setFlag(flags, FLAG_8, has_scheduled);
        flags = setFlag(flags, FLAG_19, translations_disabled);
        flags = setFlag(flags, FLAG_21, has_welcome_messages);
        flags = setFlag(flags, FLAG_16, theme_emoticon != null);
        stream.writeInt32(flags);
        stream.writeInt64(id);
        stream.writeString(about);
        participants.serializeToStream(stream);
        if (hasFlag(flags, FLAG_2)) {
            chat_photo.serializeToStream(stream);
        }
        notify_settings.serializeToStream(stream);
        if (hasFlag(flags, FLAG_13)) {
            exported_invite.serializeToStream(stream);
        }
        if (hasFlag(flags, FLAG_3)) {
            Vector.serialize(stream, bot_info);
        }
        if (hasFlag(flags, FLAG_6)) {
            stream.writeInt32(pinned_msg_id);
        }
        if (hasFlag(flags, FLAG_11)) {
            stream.writeInt32(folder_id);
        }
        if (hasFlag(flags, FLAG_12)) {
            call.serializeToStream(stream);
        }
        if (hasFlag(flags, FLAG_14)) {
            stream.writeInt32(ttl_period);
        }
        if (hasFlag(flags, FLAG_15)) {
            groupcall_default_join_as.serializeToStream(stream);
        }
        if (hasFlag(flags, FLAG_16)) {
            stream.writeString(theme_emoticon);
        }
        if (hasFlag(flags, FLAG_17)) {
            stream.writeInt32(requests_pending);
            Vector.serializeLong(stream, recent_requesters);
        }
        if (hasFlag(flags, FLAG_18)) {
            available_reactions.serializeToStream(stream);
        }
        if (hasFlag(flags, FLAG_20)) {
            stream.writeInt32(reactions_limit);
        }
    }
}
