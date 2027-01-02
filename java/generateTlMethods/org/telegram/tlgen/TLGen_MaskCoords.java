// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

public final class TLGen_MaskCoords extends TLObject {
    public static final int constructor = 0xaed6dbb2;

    public int n;
    public double x;
    public double y;
    public double zoom;

    public static TLGen_MaskCoords TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        final TLGen_MaskCoords result = TLGen_MaskCoords.constructor != constructor ? null : new TLGen_MaskCoords();
        return TLdeserialize("maskCoords", result, stream, constructor, exception);
    }

    @Override
    public String getName() {
        return "maskCoords";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        n = stream.readInt32(exception);
        x = stream.readDouble(exception);
        y = stream.readDouble(exception);
        zoom = stream.readDouble(exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeInt32(n);
        stream.writeDouble(x);
        stream.writeDouble(y);
        stream.writeDouble(zoom);
    }
}
