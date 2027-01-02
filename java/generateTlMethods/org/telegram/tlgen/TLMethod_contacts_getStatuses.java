// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.Vector;

public final class TLMethod_contacts_getStatuses extends TLMethod<Vector<TLGen_ContactStatus>> {
    public static final int constructor = 0xc4a353ee;

    @Override
    public String getName() {
        return "contacts.getStatuses";
    }

    @Override
    public Vector<TLGen_ContactStatus> deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return Vector.TLDeserialize(stream, constructor, exception, TLGen_ContactStatus::TLdeserialize);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
    }
}
