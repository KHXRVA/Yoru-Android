// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;

final class TLGen_EphemeralMessage_ephemeralMessage_layer238 extends TLGen_EphemeralMessage_ephemeralMessage {
    public static final int constructor = 0xdd27bee9;

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        flags = stream.readInt32(exception);
        flags &= ~(FLAG_13 | FLAG_14);
        out = hasFlag(flags, FLAG_0);
        welcome = hasFlag(flags, FLAG_5);
        invert_media = hasFlag(flags, FLAG_7);
        noforwards = hasFlag(flags, FLAG_12);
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
}
