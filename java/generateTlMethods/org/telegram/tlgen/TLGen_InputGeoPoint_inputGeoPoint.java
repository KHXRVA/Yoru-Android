// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

public final class TLGen_InputGeoPoint_inputGeoPoint extends TLGen_InputGeoPoint {
    public static final int constructor = 0x48222faf;

    @Override
    public String getName() {
        return "inputGeoPoint";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        flags = stream.readInt32(exception);
        lat = stream.readDouble(exception);
        _long = stream.readDouble(exception);
        if (hasFlag(flags, FLAG_0)) {
            accuracy_radius = stream.readInt32(exception);
        }
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeInt32(flags);
        stream.writeDouble(lat);
        stream.writeDouble(_long);
        if (hasFlag(flags, FLAG_0)) {
            stream.writeInt32(accuracy_radius);
        }
    }
}
