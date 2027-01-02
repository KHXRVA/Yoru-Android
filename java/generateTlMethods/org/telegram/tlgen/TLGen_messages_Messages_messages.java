// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;

import java.util.ArrayList;

public class TLGen_messages_Messages_messages extends TLGen_messages_Messages {
    public static final int constructor = 0x1d73e7ea;

    public ArrayList<TLRPC.TL_forumTopic> topics = new ArrayList<>();

    @Override
    public String getName() {
        return "messages.messages";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        messages = Vector.deserialize(stream, TLRPC.Message::TLdeserialize, exception);
        topics = Vector.deserialize(stream, TLRPC.TL_forumTopic::TLdeserialize, exception);
        chats = Vector.deserialize(stream, TLGen_Chat::TLdeserialize, exception);
        users = Vector.deserialize(stream, TLGen_User::TLdeserialize, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        Vector.serialize(stream, messages);
        Vector.serialize(stream, topics);
        Vector.serialize(stream, chats);
        Vector.serialize(stream, users);
    }
}
