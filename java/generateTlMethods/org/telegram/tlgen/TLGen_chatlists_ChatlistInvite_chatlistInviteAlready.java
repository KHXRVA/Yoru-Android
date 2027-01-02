// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.Vector;

import java.util.ArrayList;

public final class TLGen_chatlists_ChatlistInvite_chatlistInviteAlready extends TLGen_chatlists_ChatlistInvite {
    public static final int constructor = 0xfa87f659;

    public int filter_id;
    public ArrayList<TLGen_Peer> missing_peers = new ArrayList<>();
    public ArrayList<TLGen_Peer> already_peers = new ArrayList<>();
    public ArrayList<TLGen_Chat> chats = new ArrayList<>();
    public ArrayList<TLGen_User> users = new ArrayList<>();

    @Override
    public String getName() {
        return "chatlists.chatlistInviteAlready";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        filter_id = stream.readInt32(exception);
        missing_peers = Vector.deserialize(stream, TLGen_Peer::TLdeserialize, exception);
        already_peers = Vector.deserialize(stream, TLGen_Peer::TLdeserialize, exception);
        chats = Vector.deserialize(stream, TLGen_Chat::TLdeserialize, exception);
        users = Vector.deserialize(stream, TLGen_User::TLdeserialize, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeInt32(filter_id);
        Vector.serialize(stream, missing_peers);
        Vector.serialize(stream, already_peers);
        Vector.serialize(stream, chats);
        Vector.serialize(stream, users);
    }
}
