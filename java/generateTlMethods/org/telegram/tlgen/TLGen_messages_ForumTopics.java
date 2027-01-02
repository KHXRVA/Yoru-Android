// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;

import java.util.ArrayList;

public final class TLGen_messages_ForumTopics extends TLObject {
    public static final int constructor = 0xa9ce6e95;

    private int flags;
    public boolean order_by_create_date;
    public ArrayList<Long> top_icons;
    public int count;
    public ArrayList<TLRPC.TL_forumTopic> topics = new ArrayList<>();
    public ArrayList<TLRPC.Message> messages = new ArrayList<>();
    public ArrayList<TLGen_Chat> chats = new ArrayList<>();
    public ArrayList<TLGen_User> users = new ArrayList<>();
    public int pts;

    public static TLGen_messages_ForumTopics TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        final TLGen_messages_ForumTopics result = TLGen_messages_ForumTopics.constructor != constructor ? null : new TLGen_messages_ForumTopics();
        return TLdeserialize("messages.forumTopics", result, stream, constructor, exception);
    }

    @Override
    public String getName() {
        return "messages.forumTopics";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        flags = stream.readInt32(exception);
        order_by_create_date = hasFlag(flags, FLAG_0);
        if (hasFlag(flags, FLAG_1)) {
            top_icons = Vector.deserializeLong(stream, exception);
        }
        count = stream.readInt32(exception);
        topics = Vector.deserialize(stream, TLRPC.TL_forumTopic::TLdeserialize, exception);
        messages = Vector.deserialize(stream, TLRPC.Message::TLdeserialize, exception);
        chats = Vector.deserialize(stream, TLGen_Chat::TLdeserialize, exception);
        users = Vector.deserialize(stream, TLGen_User::TLdeserialize, exception);
        pts = stream.readInt32(exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_0, order_by_create_date);
        flags = setFlag(flags, FLAG_1, top_icons != null);
        stream.writeInt32(flags);
        if (hasFlag(flags, FLAG_1)) {
            Vector.serializeLong(stream, top_icons);
        }
        stream.writeInt32(count);
        Vector.serialize(stream, topics);
        Vector.serialize(stream, messages);
        Vector.serialize(stream, chats);
        Vector.serialize(stream, users);
        stream.writeInt32(pts);
    }
}
