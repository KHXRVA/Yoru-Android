// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;

final class TLGen_EphemeralMessage_ephemeralMessage_layer228 extends TLGen_EphemeralMessage_ephemeralMessage {
    public static final int constructor = 0xd9c6dc1a;

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        flags = stream.readInt32(exception);
        flags &= ~(FLAG_5 | FLAG_7 | FLAG_8 | FLAG_10 | FLAG_11 | FLAG_12 | FLAG_13 | FLAG_14);
        flags |= FLAG_9;
        out = hasFlag(flags, FLAG_0);
        id = stream.readInt32(exception);
        from_id = TLGen_Peer.TLdeserialize(stream, stream.readInt32(exception), exception);
        peer_id = TLGen_Peer.TLdeserialize(stream, stream.readInt32(exception), exception);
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
    }
}
