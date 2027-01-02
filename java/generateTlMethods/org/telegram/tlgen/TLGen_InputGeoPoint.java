// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

public abstract class TLGen_InputGeoPoint extends TLObject {
    public int flags;
    public double lat;
    public double _long;
    public int accuracy_radius;

    public static TLGen_InputGeoPoint TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        return TLdeserialize("InputGeoPoint", fromConstructor(constructor), stream, constructor, exception);
    }

    private static TLGen_InputGeoPoint fromConstructor(int constructor) {
        switch (constructor) {
            case TLGen_InputGeoPoint_inputGeoPoint.constructor:
                return new TLGen_InputGeoPoint_inputGeoPoint();
            case TLGen_InputGeoPoint_inputGeoPointEmpty.constructor:
                return new TLGen_InputGeoPoint_inputGeoPointEmpty();
        }
        return null;
    }
}
