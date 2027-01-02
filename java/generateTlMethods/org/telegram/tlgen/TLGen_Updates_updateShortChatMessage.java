// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;

public final class TLGen_Updates_updateShortChatMessage extends TLGen_Updates {
    public static final int constructor = 0x4d6deea5;

    @Override
    public String getName() {
        return "updateShortChatMessage";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        flags = stream.readInt32(exception);
        out = hasFlag(flags, FLAG_1);
        mentioned = hasFlag(flags, FLAG_4);
        media_unread = hasFlag(flags, FLAG_5);
        silent = hasFlag(flags, FLAG_13);
        id = stream.readInt32(exception);
        from_id = stream.readInt64(exception);
        chat_id = stream.readInt64(exception);
        message = stream.readString(exception);
        pts = stream.readInt32(exception);
        pts_count = stream.readInt32(exception);
        date = stream.readInt32(exception);
        if (hasFlag(flags, FLAG_2)) {
            fwd_from = TLGen_MessageFwdHeader.TLdeserialize(stream, stream.readInt32(exception), exception);
        }
        if (hasFlag(flags, FLAG_11)) {
            via_bot_id = stream.readInt64(exception);
        }
        if (hasFlag(flags, FLAG_3)) {
            reply_to = TLRPC.MessageReplyHeader.TLdeserialize(stream, stream.readInt32(exception), exception);
        }
        if (hasFlag(flags, FLAG_7)) {
            entities = Vector.deserialize(stream, TLRPC.MessageEntity::TLdeserialize, exception);
        }
        if (hasFlag(flags, FLAG_25)) {
            ttl_period = stream.readInt32(exception);
        }
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeInt32(flags);
        stream.writeInt32(id);
        stream.writeInt64(from_id);
        stream.writeInt64(chat_id);
        stream.writeString(message);
        stream.writeInt32(pts);
        stream.writeInt32(pts_count);
        stream.writeInt32(date);
        if (hasFlag(flags, FLAG_2)) {
            fwd_from.serializeToStream(stream);
        }
        if (hasFlag(flags, FLAG_11)) {
            stream.writeInt64(via_bot_id);
        }
        if (hasFlag(flags, FLAG_3)) {
            reply_to.serializeToStream(stream);
        }
        if (hasFlag(flags, FLAG_7)) {
            Vector.serialize(stream, entities);
        }
        if (hasFlag(flags, FLAG_25)) {
            stream.writeInt32(ttl_period);
        }
    }
}
