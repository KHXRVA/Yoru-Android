// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;

import java.util.ArrayList;

public final class TLGen_messages_VotesList extends TLObject {
    public static final int constructor = 0x4899484e;

    private int flags;
    public int count;
    public ArrayList<TLGen_MessagePeerVote> votes = new ArrayList<>();
    public ArrayList<TLGen_Chat> chats = new ArrayList<>();
    public ArrayList<TLGen_User> users = new ArrayList<>();
    public String next_offset;

    public static TLGen_messages_VotesList TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        final TLGen_messages_VotesList result = TLGen_messages_VotesList.constructor != constructor ? null : new TLGen_messages_VotesList();
        return TLdeserialize("messages.votesList", result, stream, constructor, exception);
    }

    @Override
    public String getName() {
        return "messages.votesList";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        flags = stream.readInt32(exception);
        count = stream.readInt32(exception);
        votes = Vector.deserialize(stream, TLGen_MessagePeerVote::TLdeserialize, exception);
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
        Vector.serialize(stream, votes);
        Vector.serialize(stream, chats);
        Vector.serialize(stream, users);
        if (hasFlag(flags, FLAG_0)) {
            stream.writeString(next_offset);
        }
    }
}
