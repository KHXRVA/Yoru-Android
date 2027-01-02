// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;

import java.util.ArrayList;

public final class TLGen_contacts_Found extends TLObject {
    public static final int constructor = 0xb3134d9d;

    public ArrayList<TLGen_Peer> my_results = new ArrayList<>();
    public ArrayList<TLGen_Peer> results = new ArrayList<>();
    public ArrayList<TLGen_Chat> chats = new ArrayList<>();
    public ArrayList<TLGen_User> users = new ArrayList<>();

    public static TLGen_contacts_Found TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        final TLGen_contacts_Found result = TLGen_contacts_Found.constructor != constructor ? null : new TLGen_contacts_Found();
        return TLdeserialize("contacts.found", result, stream, constructor, exception);
    }

    @Override
    public String getName() {
        return "contacts.found";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        my_results = Vector.deserialize(stream, TLGen_Peer::TLdeserialize, exception);
        results = Vector.deserialize(stream, TLGen_Peer::TLdeserialize, exception);
        chats = Vector.deserialize(stream, TLGen_Chat::TLdeserialize, exception);
        users = Vector.deserialize(stream, TLGen_User::TLdeserialize, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        Vector.serialize(stream, my_results);
        Vector.serialize(stream, results);
        Vector.serialize(stream, chats);
        Vector.serialize(stream, users);
    }
}
