// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;

import java.util.ArrayList;

public final class TLGen_contacts_ContactBirthdays extends TLObject {
    public static final int constructor = 0x114ff30d;

    public ArrayList<TLGen_ContactBirthday> contacts = new ArrayList<>();
    public ArrayList<TLGen_User> users = new ArrayList<>();

    public static TLGen_contacts_ContactBirthdays TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        final TLGen_contacts_ContactBirthdays result = TLGen_contacts_ContactBirthdays.constructor != constructor ? null : new TLGen_contacts_ContactBirthdays();
        return TLdeserialize("contacts.contactBirthdays", result, stream, constructor, exception);
    }

    @Override
    public String getName() {
        return "contacts.contactBirthdays";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        contacts = Vector.deserialize(stream, TLGen_ContactBirthday::TLdeserialize, exception);
        users = Vector.deserialize(stream, TLGen_User::TLdeserialize, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        Vector.serialize(stream, contacts);
        Vector.serialize(stream, users);
    }
}
