// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;

public final class TLGen_updates_Difference_differenceSlice extends TLGen_updates_Difference {
    public static final int constructor = 0x7c52f53;

    private int flags;

    @Override
    public String getName() {
        return "updates.differenceSlice";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        flags = stream.readInt32(exception);
        if (hasFlag(flags, FLAG_0)) {
            topics = Vector.deserialize(stream, TLRPC.ForumTopic::TLdeserialize, exception);
        }
        new_messages = Vector.deserialize(stream, TLRPC.Message::TLdeserialize, exception);
        new_encrypted_messages = Vector.deserialize(stream, TLGen_EncryptedMessage::TLdeserialize, exception);
        other_updates = Vector.deserialize(stream, TLGen_Update::TLdeserialize, exception);
        chats = Vector.deserialize(stream, TLGen_Chat::TLdeserialize, exception);
        users = Vector.deserialize(stream, TLGen_User::TLdeserialize, exception);
        intermediate_state = TLGen_updates_State.TLdeserialize(stream, stream.readInt32(exception), exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_0, topics != null);
        stream.writeInt32(flags);
        if (hasFlag(flags, FLAG_0)) {
            Vector.serialize(stream, topics);
        }
        Vector.serialize(stream, new_messages);
        Vector.serialize(stream, new_encrypted_messages);
        Vector.serialize(stream, other_updates);
        Vector.serialize(stream, chats);
        Vector.serialize(stream, users);
        intermediate_state.serializeToStream(stream);
    }
}
