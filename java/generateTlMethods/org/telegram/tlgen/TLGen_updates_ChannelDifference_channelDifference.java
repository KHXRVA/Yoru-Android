// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;

import java.util.ArrayList;

public final class TLGen_updates_ChannelDifference_channelDifference extends TLGen_updates_ChannelDifference {
    public static final int constructor = 0xd29de13d;

    public ArrayList<TLRPC.ForumTopic> topics;

    @Override
    public String getName() {
        return "updates.channelDifference";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        flags = stream.readInt32(exception);
        isFinal = hasFlag(flags, FLAG_0);
        pts = stream.readInt32(exception);
        if (hasFlag(flags, FLAG_1)) {
            timeout = stream.readInt32(exception);
        }
        if (hasFlag(flags, FLAG_2)) {
            topics = Vector.deserialize(stream, TLRPC.ForumTopic::TLdeserialize, exception);
        }
        new_messages = Vector.deserialize(stream, TLRPC.Message::TLdeserialize, exception);
        other_updates = Vector.deserialize(stream, TLGen_Update::TLdeserialize, exception);
        chats = Vector.deserialize(stream, TLGen_Chat::TLdeserialize, exception);
        users = Vector.deserialize(stream, TLGen_User::TLdeserialize, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_0, isFinal);
        flags = setFlag(flags, FLAG_2, topics != null);
        stream.writeInt32(flags);
        stream.writeInt32(pts);
        if (hasFlag(flags, FLAG_1)) {
            stream.writeInt32(timeout);
        }
        if (hasFlag(flags, FLAG_2)) {
            Vector.serialize(stream, topics);
        }
        Vector.serialize(stream, new_messages);
        Vector.serialize(stream, other_updates);
        Vector.serialize(stream, chats);
        Vector.serialize(stream, users);
    }
}
