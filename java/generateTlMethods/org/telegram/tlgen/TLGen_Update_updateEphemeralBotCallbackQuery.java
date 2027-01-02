// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

public final class TLGen_Update_updateEphemeralBotCallbackQuery extends TLGen_Update {
    public static final int constructor = 0x7c1079d6;

    private int flags;
    public long query_id;
    public long user_id;
    public TLGen_Peer peer;
    public int msg_id;
    public byte[] data;
    public long chat_instance;
    public TLGen_EphemeralMessage message;

    @Override
    public String getName() {
        return "updateEphemeralBotCallbackQuery";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        flags = stream.readInt32(exception);
        query_id = stream.readInt64(exception);
        user_id = stream.readInt64(exception);
        if (hasFlag(flags, FLAG_0)) {
            peer = TLGen_Peer.TLdeserialize(stream, stream.readInt32(exception), exception);
        }
        msg_id = stream.readInt32(exception);
        data = stream.readByteArray(exception);
        if (hasFlag(flags, FLAG_1)) {
            chat_instance = stream.readInt64(exception);
        }
        message = TLGen_EphemeralMessage.TLdeserialize(stream, stream.readInt32(exception), exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_0, peer != null);
        stream.writeInt32(flags);
        stream.writeInt64(query_id);
        stream.writeInt64(user_id);
        if (hasFlag(flags, FLAG_0)) {
            peer.serializeToStream(stream);
        }
        stream.writeInt32(msg_id);
        stream.writeByteArray(data);
        if (hasFlag(flags, FLAG_1)) {
            stream.writeInt64(chat_instance);
        }
        message.serializeToStream(stream);
    }
}
