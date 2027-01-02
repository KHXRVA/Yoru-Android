// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;

final class TLGen_GeoPoint_geoPoint_layer119 extends TLGen_GeoPoint_geoPoint {
    public static final int constructor = 0x296f104;

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        _long = stream.readDouble(exception);
        lat = stream.readDouble(exception);
        access_hash = stream.readInt64(exception);
    }
}
