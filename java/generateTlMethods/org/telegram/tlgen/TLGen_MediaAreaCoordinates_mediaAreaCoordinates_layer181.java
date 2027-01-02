// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;

final class TLGen_MediaAreaCoordinates_mediaAreaCoordinates_layer181 extends TLGen_MediaAreaCoordinates_mediaAreaCoordinates {
    public static final int constructor = 0x3d1ea4e;

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        x = stream.readDouble(exception);
        y = stream.readDouble(exception);
        w = stream.readDouble(exception);
        h = stream.readDouble(exception);
        rotation = stream.readDouble(exception);
    }
}
