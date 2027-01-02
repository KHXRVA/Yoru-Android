// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

public final class TLGen_NearestDc extends TLObject {
    public static final int constructor = 0x8e1a1775;

    public String country;
    public int this_dc;
    public int nearest_dc;

    public static TLGen_NearestDc TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        final TLGen_NearestDc result = TLGen_NearestDc.constructor != constructor ? null : new TLGen_NearestDc();
        return TLdeserialize("nearestDc", result, stream, constructor, exception);
    }

    @Override
    public String getName() {
        return "nearestDc";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        country = stream.readString(exception);
        this_dc = stream.readInt32(exception);
        nearest_dc = stream.readInt32(exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeString(country);
        stream.writeInt32(this_dc);
        stream.writeInt32(nearest_dc);
    }
}
