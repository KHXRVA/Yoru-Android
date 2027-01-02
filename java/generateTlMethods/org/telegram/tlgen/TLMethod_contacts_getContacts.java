// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;

public final class TLMethod_contacts_getContacts extends TLMethod<TLGen_contacts_Contacts> {
    public static final int constructor = 0x5dd69e12;

    public long hash;

    @Override
    public String getName() {
        return "contacts.getContacts";
    }

    @Override
    public TLGen_contacts_Contacts deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLGen_contacts_Contacts.TLdeserialize(stream, constructor, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeInt64(hash);
    }
}
