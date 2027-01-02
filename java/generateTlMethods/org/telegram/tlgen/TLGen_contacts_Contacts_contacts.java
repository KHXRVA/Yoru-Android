// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.Vector;

public final class TLGen_contacts_Contacts_contacts extends TLGen_contacts_Contacts {
    public static final int constructor = 0xeae87e42;

    @Override
    public String getName() {
        return "contacts.contacts";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        contacts = Vector.deserialize(stream, TLGen_Contact::TLdeserialize, exception);
        saved_count = stream.readInt32(exception);
        users = Vector.deserialize(stream, TLGen_User::TLdeserialize, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        Vector.serialize(stream, contacts);
        stream.writeInt32(saved_count);
        Vector.serialize(stream, users);
    }
}
