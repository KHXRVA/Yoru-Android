// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;

final class TLGen_InputReplyTo_inputReplyToMessage_layer231 extends TLGen_InputReplyTo_inputReplyToMessage {
    public static final int constructor = 0x3bd4b7c2;

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        flags = stream.readInt32(exception);
        flags &= ~FLAG_8;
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
    }
}
