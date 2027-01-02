// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.Vector;

import java.util.ArrayList;

public final class TLMethod_contacts_importContacts extends TLMethod<TLGen_contacts_ImportedContacts> {
    public static final int constructor = 0x2c800be5;

    public ArrayList<TLGen_InputContact> contacts = new ArrayList<>();

    @Override
    public String getName() {
        return "contacts.importContacts";
    }

    @Override
    public TLGen_contacts_ImportedContacts deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLGen_contacts_ImportedContacts.TLdeserialize(stream, constructor, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        Vector.serialize(stream, contacts);
    }
}
