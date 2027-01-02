// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

public final class TLGen_InputWebFileLocation_inputWebFileGeoPointLocation extends TLGen_InputWebFileLocation {
    public static final int constructor = 0x9f2221c9;

    public TLGen_InputGeoPoint geo_point;
    public long access_hash;
    public int w;
    public int h;
    public int zoom;
    public int scale;

    @Override
    public String getName() {
        return "inputWebFileGeoPointLocation";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        geo_point = TLGen_InputGeoPoint.TLdeserialize(stream, stream.readInt32(exception), exception);
        access_hash = stream.readInt64(exception);
        w = stream.readInt32(exception);
        h = stream.readInt32(exception);
        zoom = stream.readInt32(exception);
        scale = stream.readInt32(exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        geo_point.serializeToStream(stream);
        stream.writeInt64(access_hash);
        stream.writeInt32(w);
        stream.writeInt32(h);
        stream.writeInt32(zoom);
        stream.writeInt32(scale);
    }
}
