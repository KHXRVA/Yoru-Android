// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;

public final class TLMethod_contacts_getLocated extends TLMethod<TLGen_Updates> {
    public static final int constructor = 0xd348bc44;

    private int flags;
    public boolean background;
    public TLGen_InputGeoPoint geo_point;
    public int self_expires;

    @Override
    public String getName() {
        return "contacts.getLocated";
    }

    @Override
    public TLGen_Updates deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLGen_Updates.TLdeserialize(stream, constructor, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_1, background);
        stream.writeInt32(flags);
        geo_point.serializeToStream(stream);
        if (hasFlag(flags, FLAG_0)) {
            stream.writeInt32(self_expires);
        }
    }
}
