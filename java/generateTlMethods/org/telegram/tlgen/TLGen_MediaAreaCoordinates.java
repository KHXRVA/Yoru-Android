// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

public abstract class TLGen_MediaAreaCoordinates extends TLObject {
    public int flags;
    public double x;
    public double y;
    public double w;
    public double h;
    public double rotation;
    public double radius;

    public static TLGen_MediaAreaCoordinates TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        return TLdeserialize("MediaAreaCoordinates", fromConstructor(constructor), stream, constructor, exception);
    }

    private static TLGen_MediaAreaCoordinates fromConstructor(int constructor) {
        switch (constructor) {
            case TLGen_MediaAreaCoordinates_mediaAreaCoordinates.constructor:
                return new TLGen_MediaAreaCoordinates_mediaAreaCoordinates();
            case TLGen_MediaAreaCoordinates_mediaAreaCoordinates_layer181.constructor:
                return new TLGen_MediaAreaCoordinates_mediaAreaCoordinates_layer181();
        }
        return null;
    }
}
