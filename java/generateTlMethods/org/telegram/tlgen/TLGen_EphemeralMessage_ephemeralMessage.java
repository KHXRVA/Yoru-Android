// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;

public class TLGen_EphemeralMessage_ephemeralMessage extends TLGen_EphemeralMessage {
    public static final int constructor = 0xfb9b5858;

    @Override
    public String getName() {
        return "ephemeralMessage";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        flags = stream.readInt32(exception);
        out = hasFlag(flags, FLAG_0);
        welcome = hasFlag(flags, FLAG_5);
        invert_media = hasFlag(flags, FLAG_7);
        noforwards = hasFlag(flags, FLAG_12);
        transcribed = hasFlag(flags, FLAG_13);
        id = stream.readInt32(exception);
        from_id = TLGen_Peer.TLdeserialize(stream, stream.readInt32(exception), exception);
        if (hasFlag(flags, FLAG_9)) {
            peer_id = TLGen_Peer.TLdeserialize(stream, stream.readInt32(exception), exception);
        }
        receiver_id = stream.readInt64(exception);
        if (hasFlag(flags, FLAG_1)) {
            top_msg_id = stream.readInt32(exception);
        }
        date = stream.readInt32(exception);
        message = stream.readString(exception);
        if (hasFlag(flags, FLAG_14)) {
            transcription_timestamps = Vector.deserialize(stream, TLGen_TranscriptionTimestamp::TLdeserialize, exception);
        }
        if (hasFlag(flags, FLAG_2)) {
            entities = Vector.deserialize(stream, TLRPC.MessageEntity::TLdeserialize, exception);
        }
        if (hasFlag(flags, FLAG_3)) {
            media = TLRPC.MessageMedia.TLdeserialize(stream, stream.readInt32(exception), exception);
        }
        if (hasFlag(flags, FLAG_4)) {
            reply_markup = TLRPC.ReplyMarkup.TLdeserialize(stream, stream.readInt32(exception), exception);
        }
        if (hasFlag(flags, FLAG_6)) {
            reply_to = TLRPC.MessageReplyHeader.TLdeserialize(stream, stream.readInt32(exception), exception);
        }
        if (hasFlag(flags, FLAG_8)) {
            rich_message = TLGen_RichMessage.TLdeserialize(stream, stream.readInt32(exception), exception);
        }
        if (hasFlag(flags, FLAG_10)) {
            chat_instance = stream.readInt64(exception);
        }
        if (hasFlag(flags, FLAG_11)) {
            anchor_msg_id = stream.readInt32(exception);
        }
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_0, out);
        flags = setFlag(flags, FLAG_5, welcome);
        flags = setFlag(flags, FLAG_7, invert_media);
        flags = setFlag(flags, FLAG_12, noforwards);
        flags = setFlag(flags, FLAG_13, transcribed);
        flags = setFlag(flags, FLAG_9, peer_id != null);
        flags = setFlag(flags, FLAG_14, transcription_timestamps != null);
        flags = setFlag(flags, FLAG_2, entities != null);
        flags = setFlag(flags, FLAG_3, media != null);
        flags = setFlag(flags, FLAG_4, reply_markup != null);
        flags = setFlag(flags, FLAG_6, reply_to != null);
        flags = setFlag(flags, FLAG_8, rich_message != null);
        stream.writeInt32(flags);
        stream.writeInt32(id);
        from_id.serializeToStream(stream);
        if (hasFlag(flags, FLAG_9)) {
            peer_id.serializeToStream(stream);
        }
        stream.writeInt64(receiver_id);
        if (hasFlag(flags, FLAG_1)) {
            stream.writeInt32(top_msg_id);
        }
        stream.writeInt32(date);
        stream.writeString(message);
        if (hasFlag(flags, FLAG_14)) {
            Vector.serialize(stream, transcription_timestamps);
        }
        if (hasFlag(flags, FLAG_2)) {
            Vector.serialize(stream, entities);
        }
        if (hasFlag(flags, FLAG_3)) {
            media.serializeToStream(stream);
        }
        if (hasFlag(flags, FLAG_4)) {
            reply_markup.serializeToStream(stream);
        }
        if (hasFlag(flags, FLAG_6)) {
            reply_to.serializeToStream(stream);
        }
        if (hasFlag(flags, FLAG_8)) {
            rich_message.serializeToStream(stream);
        }
        if (hasFlag(flags, FLAG_10)) {
            stream.writeInt64(chat_instance);
        }
        if (hasFlag(flags, FLAG_11)) {
            stream.writeInt32(anchor_msg_id);
        }
    }
}
