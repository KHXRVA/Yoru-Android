// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;

final class TLGen_MediaArea_mediaAreaGeoPoint_layer181 extends TLGen_MediaArea_mediaAreaGeoPoint {
    public static final int constructor = 0xdf8b3b22;

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        coordinates = TLGen_MediaAreaCoordinates.TLdeserialize(stream, stream.readInt32(exception), exception);
        geo = TLGen_GeoPoint.TLdeserialize(stream, stream.readInt32(exception), exception);
    }
}
