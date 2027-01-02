// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;

import java.util.ArrayList;

public final class TLGen_messages_Messages_channelMessages extends TLGen_messages_Messages {
    public static final int constructor = 0xc776ba4e;

    public boolean inexact;
    public ArrayList<TLRPC.TL_forumTopic> topics = new ArrayList<>();

    @Override
    public String getName() {
        return "messages.channelMessages";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        flags = stream.readInt32(exception);
        inexact = hasFlag(flags, FLAG_1);
        pts = stream.readInt32(exception);
        count = stream.readInt32(exception);
        if (hasFlag(flags, FLAG_2)) {
            offset_id_offset = stream.readInt32(exception);
        }
        messages = Vector.deserialize(stream, TLRPC.Message::TLdeserialize, exception);
        topics = Vector.deserialize(stream, TLRPC.TL_forumTopic::TLdeserialize, exception);
        chats = Vector.deserialize(stream, TLGen_Chat::TLdeserialize, exception);
        users = Vector.deserialize(stream, TLGen_User::TLdeserialize, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_1, inexact);
        stream.writeInt32(flags);
        stream.writeInt32(pts);
        stream.writeInt32(count);
        if (hasFlag(flags, FLAG_2)) {
            stream.writeInt32(offset_id_offset);
        }
        Vector.serialize(stream, messages);
        Vector.serialize(stream, topics);
        Vector.serialize(stream, chats);
        Vector.serialize(stream, users);
    }
}
