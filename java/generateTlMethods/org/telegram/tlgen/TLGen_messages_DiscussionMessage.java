// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;

import java.util.ArrayList;

public final class TLGen_messages_DiscussionMessage extends TLObject {
    public static final int constructor = 0xa6341782;

    private int flags;
    public ArrayList<TLRPC.Message> messages = new ArrayList<>();
    public int max_id;
    public int read_inbox_max_id;
    public int read_outbox_max_id;
    public int unread_count;
    public ArrayList<TLGen_Chat> chats = new ArrayList<>();
    public ArrayList<TLGen_User> users = new ArrayList<>();

    public static TLGen_messages_DiscussionMessage TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        final TLGen_messages_DiscussionMessage result = TLGen_messages_DiscussionMessage.constructor != constructor ? null : new TLGen_messages_DiscussionMessage();
        return TLdeserialize("messages.discussionMessage", result, stream, constructor, exception);
    }

    @Override
    public String getName() {
        return "messages.discussionMessage";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        flags = stream.readInt32(exception);
        messages = Vector.deserialize(stream, TLRPC.Message::TLdeserialize, exception);
        if (hasFlag(flags, FLAG_0)) {
            max_id = stream.readInt32(exception);
        }
        if (hasFlag(flags, FLAG_1)) {
            read_inbox_max_id = stream.readInt32(exception);
        }
        if (hasFlag(flags, FLAG_2)) {
            read_outbox_max_id = stream.readInt32(exception);
        }
        unread_count = stream.readInt32(exception);
        chats = Vector.deserialize(stream, TLGen_Chat::TLdeserialize, exception);
        users = Vector.deserialize(stream, TLGen_User::TLdeserialize, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeInt32(flags);
        Vector.serialize(stream, messages);
        if (hasFlag(flags, FLAG_0)) {
            stream.writeInt32(max_id);
        }
        if (hasFlag(flags, FLAG_1)) {
            stream.writeInt32(read_inbox_max_id);
        }
        if (hasFlag(flags, FLAG_2)) {
            stream.writeInt32(read_outbox_max_id);
        }
        stream.writeInt32(unread_count);
        Vector.serialize(stream, chats);
        Vector.serialize(stream, users);
    }
}
