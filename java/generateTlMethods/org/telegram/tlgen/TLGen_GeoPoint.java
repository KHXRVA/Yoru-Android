// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

public abstract class TLGen_GeoPoint extends TLObject {
    public double _long;
    public double lat;
    public int accuracy_radius;
    public long access_hash;

    public static TLGen_GeoPoint TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        return TLdeserialize("GeoPoint", fromConstructor(constructor), stream, constructor, exception);
    }

    private static TLGen_GeoPoint fromConstructor(int constructor) {
        switch (constructor) {
            case TLGen_GeoPoint_geoPoint.constructor:
                return new TLGen_GeoPoint_geoPoint();
            case TLGen_GeoPoint_geoPoint_layer119.constructor:
                return new TLGen_GeoPoint_geoPoint_layer119();
            case TLRPC.TL_geoPoint_layer81.constructor:
                return new TLRPC.TL_geoPoint_layer81();
            case TLGen_GeoPoint_geoPointEmpty.constructor:
                return new TLGen_GeoPoint_geoPointEmpty();
        }
        return null;
    }
}
