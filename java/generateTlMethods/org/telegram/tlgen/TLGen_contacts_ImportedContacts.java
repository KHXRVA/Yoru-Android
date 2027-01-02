// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;

import java.util.ArrayList;

public final class TLGen_contacts_ImportedContacts extends TLObject {
    public static final int constructor = 0x77d01c3b;

    public ArrayList<TLGen_ImportedContact> imported = new ArrayList<>();
    public ArrayList<TLGen_PopularContact> popular_invites = new ArrayList<>();
    public ArrayList<Long> retry_contacts = new ArrayList<>();
    public ArrayList<TLGen_User> users = new ArrayList<>();

    public static TLGen_contacts_ImportedContacts TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        final TLGen_contacts_ImportedContacts result = TLGen_contacts_ImportedContacts.constructor != constructor ? null : new TLGen_contacts_ImportedContacts();
        return TLdeserialize("contacts.importedContacts", result, stream, constructor, exception);
    }

    @Override
    public String getName() {
        return "contacts.importedContacts";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        imported = Vector.deserialize(stream, TLGen_ImportedContact::TLdeserialize, exception);
        popular_invites = Vector.deserialize(stream, TLGen_PopularContact::TLdeserialize, exception);
        retry_contacts = Vector.deserializeLong(stream, exception);
        users = Vector.deserialize(stream, TLGen_User::TLdeserialize, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        Vector.serialize(stream, imported);
        Vector.serialize(stream, popular_invites);
        Vector.serializeLong(stream, retry_contacts);
        Vector.serialize(stream, users);
    }
}
