// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.OutputSerializedData;

public final class TLGen_contacts_Contacts_contactsNotModified extends TLGen_contacts_Contacts {
    public static final int constructor = 0xb74ba9d2;

    @Override
    public String getName() {
        return "contacts.contactsNotModified";
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
    }
}
