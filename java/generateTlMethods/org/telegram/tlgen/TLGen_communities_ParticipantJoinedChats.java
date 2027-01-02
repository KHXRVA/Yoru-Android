// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;

import java.util.ArrayList;

public final class TLGen_communities_ParticipantJoinedChats extends TLObject {
    public static final int constructor = 0x8d78512a;

    public ArrayList<Long> creator_chat_ids = new ArrayList<>();
    public ArrayList<Long> joined_chat_ids = new ArrayList<>();
    public ArrayList<TLGen_Chat> chats = new ArrayList<>();
    public ArrayList<TLGen_User> users = new ArrayList<>();

    public static TLGen_communities_ParticipantJoinedChats TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        final TLGen_communities_ParticipantJoinedChats result = TLGen_communities_ParticipantJoinedChats.constructor != constructor ? null : new TLGen_communities_ParticipantJoinedChats();
        return TLdeserialize("communities.participantJoinedChats", result, stream, constructor, exception);
    }

    @Override
    public String getName() {
        return "communities.participantJoinedChats";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        creator_chat_ids = Vector.deserializeLong(stream, exception);
        joined_chat_ids = Vector.deserializeLong(stream, exception);
        chats = Vector.deserialize(stream, TLGen_Chat::TLdeserialize, exception);
        users = Vector.deserialize(stream, TLGen_User::TLdeserialize, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        Vector.serializeLong(stream, creator_chat_ids);
        Vector.serializeLong(stream, joined_chat_ids);
        Vector.serialize(stream, chats);
        Vector.serialize(stream, users);
    }
}
