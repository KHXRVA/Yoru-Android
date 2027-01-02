// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.tl.TL_stories;

public class TLGen_MediaArea_mediaAreaGeoPoint extends TLGen_MediaArea {
    public static final int constructor = 0xcad5452d;

    public int flags;
    public TLGen_GeoPoint geo;
    public TL_stories.TL_geoPointAddress address;

    @Override
    public String getName() {
        return "mediaAreaGeoPoint";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        flags = stream.readInt32(exception);
        coordinates = TLGen_MediaAreaCoordinates.TLdeserialize(stream, stream.readInt32(exception), exception);
        geo = TLGen_GeoPoint.TLdeserialize(stream, stream.readInt32(exception), exception);
        if (hasFlag(flags, FLAG_0)) {
            address = TL_stories.TL_geoPointAddress.TLdeserialize(stream, stream.readInt32(exception), exception);
        }
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeInt32(flags);
        coordinates.serializeToStream(stream);
        geo.serializeToStream(stream);
        if (hasFlag(flags, FLAG_0)) {
            address.serializeToStream(stream);
        }
    }
}
