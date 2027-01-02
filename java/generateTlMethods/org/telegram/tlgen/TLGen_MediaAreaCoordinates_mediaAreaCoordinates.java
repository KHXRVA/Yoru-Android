// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

public class TLGen_MediaAreaCoordinates_mediaAreaCoordinates extends TLGen_MediaAreaCoordinates {
    public static final int constructor = 0xcfc9e002;

    @Override
    public String getName() {
        return "mediaAreaCoordinates";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        flags = stream.readInt32(exception);
        x = stream.readDouble(exception);
        y = stream.readDouble(exception);
        w = stream.readDouble(exception);
        h = stream.readDouble(exception);
        rotation = stream.readDouble(exception);
        if (hasFlag(flags, FLAG_0)) {
            radius = stream.readDouble(exception);
        }
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeInt32(flags);
        stream.writeDouble(x);
        stream.writeDouble(y);
        stream.writeDouble(w);
        stream.writeDouble(h);
        stream.writeDouble(rotation);
        if (hasFlag(flags, FLAG_0)) {
            stream.writeDouble(radius);
        }
    }
}
