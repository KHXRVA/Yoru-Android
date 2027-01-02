// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

public final class TLGen_MediaArea_mediaAreaVenue extends TLGen_MediaArea {
    public static final int constructor = 0xbe82db9c;

    public TLGen_GeoPoint geo;
    public String title;
    public String address;
    public String provider;
    public String venue_id;
    public String venue_type;

    @Override
    public String getName() {
        return "mediaAreaVenue";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        coordinates = TLGen_MediaAreaCoordinates.TLdeserialize(stream, stream.readInt32(exception), exception);
        geo = TLGen_GeoPoint.TLdeserialize(stream, stream.readInt32(exception), exception);
        title = stream.readString(exception);
        address = stream.readString(exception);
        provider = stream.readString(exception);
        venue_id = stream.readString(exception);
        venue_type = stream.readString(exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        coordinates.serializeToStream(stream);
        geo.serializeToStream(stream);
        stream.writeString(title);
        stream.writeString(address);
        stream.writeString(provider);
        stream.writeString(venue_id);
        stream.writeString(venue_type);
    }
}
