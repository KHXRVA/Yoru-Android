// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
import org.telegram.tgnet.tl.TL_iv;

public class TLGen_InputReplyTo_inputReplyToMessage extends TLGen_InputReplyTo {
    public static final int constructor = 0x75c1ad70;

    public int top_msg_id;
    public int todo_item_id;
    public byte[] poll_option;

    @Override
    public String getName() {
        return "inputReplyToMessage";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        flags = stream.readInt32(exception);
        reply_to_msg_id = stream.readInt32(exception);
        if (hasFlag(flags, FLAG_0)) {
            top_msg_id = stream.readInt32(exception);
        }
        if (hasFlag(flags, FLAG_1)) {
            reply_to_peer_id = TLGen_InputPeer.TLdeserialize(stream, stream.readInt32(exception), exception);
        }
        if (hasFlag(flags, FLAG_2)) {
            quote_text = stream.readString(exception);
        }
        if (hasFlag(flags, FLAG_3)) {
            quote_entities = Vector.deserialize(stream, TLRPC.MessageEntity::TLdeserialize, exception);
        }
        if (hasFlag(flags, FLAG_4)) {
            quote_offset = stream.readInt32(exception);
        }
        if (hasFlag(flags, FLAG_5)) {
            monoforum_peer_id = TLGen_InputPeer.TLdeserialize(stream, stream.readInt32(exception), exception);
        }
        if (hasFlag(flags, FLAG_6)) {
            todo_item_id = stream.readInt32(exception);
        }
        if (hasFlag(flags, FLAG_7)) {
            poll_option = stream.readByteArray(exception);
        }
        if (hasFlag(flags, FLAG_8)) {
            quote_rich = Vector.deserialize(stream, TL_iv.RichText::TLdeserialize, exception);
        }
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_5, monoforum_peer_id != null);
        flags = setFlag(flags, FLAG_7, poll_option != null);
        flags = setFlag(flags, FLAG_8, quote_rich != null);
        stream.writeInt32(flags);
        stream.writeInt32(reply_to_msg_id);
        if (hasFlag(flags, FLAG_0)) {
            stream.writeInt32(top_msg_id);
        }
        if (hasFlag(flags, FLAG_1)) {
            reply_to_peer_id.serializeToStream(stream);
        }
        if (hasFlag(flags, FLAG_2)) {
            stream.writeString(quote_text);
        }
        if (hasFlag(flags, FLAG_3)) {
            Vector.serialize(stream, quote_entities);
        }
        if (hasFlag(flags, FLAG_4)) {
            stream.writeInt32(quote_offset);
        }
        if (hasFlag(flags, FLAG_5)) {
            monoforum_peer_id.serializeToStream(stream);
        }
        if (hasFlag(flags, FLAG_6)) {
            stream.writeInt32(todo_item_id);
        }
        if (hasFlag(flags, FLAG_7)) {
            stream.writeByteArray(poll_option);
        }
        if (hasFlag(flags, FLAG_8)) {
            Vector.serialize(stream, quote_rich);
        }
    }
}
