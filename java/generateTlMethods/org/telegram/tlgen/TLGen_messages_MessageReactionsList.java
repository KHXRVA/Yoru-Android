// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;

import java.util.ArrayList;

public final class TLGen_messages_MessageReactionsList extends TLObject {
    public static final int constructor = 0x31bd492d;

    private int flags;
    public int count;
    public ArrayList<TLGen_MessagePeerReaction> reactions = new ArrayList<>();
    public ArrayList<TLGen_Chat> chats = new ArrayList<>();
    public ArrayList<TLGen_User> users = new ArrayList<>();
    public String next_offset;

    public static TLGen_messages_MessageReactionsList TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        final TLGen_messages_MessageReactionsList result = TLGen_messages_MessageReactionsList.constructor != constructor ? null : new TLGen_messages_MessageReactionsList();
        return TLdeserialize("messages.messageReactionsList", result, stream, constructor, exception);
    }

    @Override
    public String getName() {
        return "messages.messageReactionsList";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        flags = stream.readInt32(exception);
        count = stream.readInt32(exception);
        reactions = Vector.deserialize(stream, TLGen_MessagePeerReaction::TLdeserialize, exception);
        chats = Vector.deserialize(stream, TLGen_Chat::TLdeserialize, exception);
        users = Vector.deserialize(stream, TLGen_User::TLdeserialize, exception);
        if (hasFlag(flags, FLAG_0)) {
            next_offset = stream.readString(exception);
        }
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeInt32(flags);
        stream.writeInt32(count);
        Vector.serialize(stream, reactions);
        Vector.serialize(stream, chats);
        Vector.serialize(stream, users);
        if (hasFlag(flags, FLAG_0)) {
            stream.writeString(next_offset);
        }
    }
}
