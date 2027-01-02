// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;

import java.util.ArrayList;

public final class TLGen_messages_Dialogs_dialogsSlice extends TLGen_messages_Dialogs {
    public static final int constructor = 0xd1747044;

    private int flags;
    public ArrayList<TLRPC.ForumTopic> topics;

    @Override
    public String getName() {
        return "messages.dialogsSlice";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        flags = stream.readInt32(exception);
        count = stream.readInt32(exception);
        if (hasFlag(flags, FLAG_0)) {
            topics = Vector.deserialize(stream, TLRPC.ForumTopic::TLdeserialize, exception);
        }
        dialogs = Vector.deserialize(stream, TLGen_Dialog::TLdeserialize, exception);
        messages = Vector.deserialize(stream, TLRPC.Message::TLdeserialize, exception);
        chats = Vector.deserialize(stream, TLGen_Chat::TLdeserialize, exception);
        users = Vector.deserialize(stream, TLGen_User::TLdeserialize, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_0, topics != null);
        stream.writeInt32(flags);
        stream.writeInt32(count);
        if (hasFlag(flags, FLAG_0)) {
            Vector.serialize(stream, topics);
        }
        Vector.serialize(stream, dialogs);
        Vector.serialize(stream, messages);
        Vector.serialize(stream, chats);
        Vector.serialize(stream, users);
    }
}
