// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.Vector;

public final class TLMethod_contacts_getContactIDs extends TLMethod<Vector<Vector.Int>> {
    public static final int constructor = 0x7adc669d;

    public long hash;

    @Override
    public String getName() {
        return "contacts.getContactIDs";
    }

    @Override
    public Vector<Vector.Int> deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return Vector.TLDeserializeInt(stream, constructor, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeInt64(hash);
    }
}
