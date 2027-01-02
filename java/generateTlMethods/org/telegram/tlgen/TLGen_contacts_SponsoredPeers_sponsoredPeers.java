// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.Vector;

import java.util.ArrayList;

public final class TLGen_contacts_SponsoredPeers_sponsoredPeers extends TLGen_contacts_SponsoredPeers {
    public static final int constructor = 0xeb032884;

    public ArrayList<TLGen_SponsoredPeer> peers = new ArrayList<>();
    public ArrayList<TLGen_Chat> chats = new ArrayList<>();
    public ArrayList<TLGen_User> users = new ArrayList<>();

    @Override
    public String getName() {
        return "contacts.sponsoredPeers";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        peers = Vector.deserialize(stream, TLGen_SponsoredPeer::TLdeserialize, exception);
        chats = Vector.deserialize(stream, TLGen_Chat::TLdeserialize, exception);
        users = Vector.deserialize(stream, TLGen_User::TLdeserialize, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        Vector.serialize(stream, peers);
        Vector.serialize(stream, chats);
        Vector.serialize(stream, users);
    }
}
