// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;

import java.util.ArrayList;

public final class TLGen_messages_PeerDialogs extends TLObject {
    public static final int constructor = 0xa749f3e5;

    private int flags;
    public ArrayList<TLRPC.ForumTopic> topics;
    public ArrayList<TLGen_Dialog> dialogs = new ArrayList<>();
    public ArrayList<TLRPC.Message> messages = new ArrayList<>();
    public ArrayList<TLGen_Chat> chats = new ArrayList<>();
    public ArrayList<TLGen_User> users = new ArrayList<>();
    public TLGen_updates_State state;

    public static TLGen_messages_PeerDialogs TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        final TLGen_messages_PeerDialogs result = TLGen_messages_PeerDialogs.constructor != constructor ? null : new TLGen_messages_PeerDialogs();
        return TLdeserialize("messages.peerDialogs", result, stream, constructor, exception);
    }

    @Override
    public String getName() {
        return "messages.peerDialogs";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        flags = stream.readInt32(exception);
        if (hasFlag(flags, FLAG_0)) {
            topics = Vector.deserialize(stream, TLRPC.ForumTopic::TLdeserialize, exception);
        }
        dialogs = Vector.deserialize(stream, TLGen_Dialog::TLdeserialize, exception);
        messages = Vector.deserialize(stream, TLRPC.Message::TLdeserialize, exception);
        chats = Vector.deserialize(stream, TLGen_Chat::TLdeserialize, exception);
        users = Vector.deserialize(stream, TLGen_User::TLdeserialize, exception);
        state = TLGen_updates_State.TLdeserialize(stream, stream.readInt32(exception), exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_0, topics != null);
        stream.writeInt32(flags);
        if (hasFlag(flags, FLAG_0)) {
            Vector.serialize(stream, topics);
        }
        Vector.serialize(stream, dialogs);
        Vector.serialize(stream, messages);
        Vector.serialize(stream, chats);
        Vector.serialize(stream, users);
        state.serializeToStream(stream);
    }
}
