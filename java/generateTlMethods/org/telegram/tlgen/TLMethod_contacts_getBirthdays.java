// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;

public final class TLMethod_contacts_getBirthdays extends TLMethod<TLGen_contacts_ContactBirthdays> {
    public static final int constructor = 0xdaeda864;

    @Override
    public String getName() {
        return "contacts.getBirthdays";
    }

    @Override
    public TLGen_contacts_ContactBirthdays deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLGen_contacts_ContactBirthdays.TLdeserialize(stream, constructor, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
    }
}
