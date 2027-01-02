// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

public class TLGen_GeoPoint_geoPoint extends TLGen_GeoPoint {
    public static final int constructor = 0xb2a2f663;

    public int flags;

    @Override
    public String getName() {
        return "geoPoint";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        flags = stream.readInt32(exception);
        _long = stream.readDouble(exception);
        lat = stream.readDouble(exception);
        access_hash = stream.readInt64(exception);
        if (hasFlag(flags, FLAG_0)) {
            accuracy_radius = stream.readInt32(exception);
        }
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeInt32(flags);
        stream.writeDouble(_long);
        stream.writeDouble(lat);
        stream.writeInt64(access_hash);
        if (hasFlag(flags, FLAG_0)) {
            stream.writeInt32(accuracy_radius);
        }
    }
}
