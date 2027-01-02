// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

public final class TLGen_ContactBirthday extends TLObject {
    public static final int constructor = 0x1d998733;

    public long contact_id;
    public TLGen_Birthday birthday;

    public static TLGen_ContactBirthday TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        final TLGen_ContactBirthday result = TLGen_ContactBirthday.constructor != constructor ? null : new TLGen_ContactBirthday();
        return TLdeserialize("contactBirthday", result, stream, constructor, exception);
    }

    @Override
    public String getName() {
        return "contactBirthday";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        contact_id = stream.readInt64(exception);
        birthday = TLGen_Birthday.TLdeserialize(stream, stream.readInt32(exception), exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeInt64(contact_id);
        birthday.serializeToStream(stream);
    }
}
