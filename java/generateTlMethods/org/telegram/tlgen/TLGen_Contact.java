// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

public class TLGen_Contact extends TLObject {
    public static final int constructor = 0x145ade0b;

    public long user_id;
    public boolean mutual;

    public static TLGen_Contact TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        final TLGen_Contact result = TLGen_Contact.constructor != constructor ? null : new TLGen_Contact();
        return TLdeserialize("contact", result, stream, constructor, exception);
    }

    @Override
    public String getName() {
        return "contact";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        user_id = stream.readInt64(exception);
        mutual = stream.readBool(exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeInt64(user_id);
        stream.writeBool(mutual);
    }
}
