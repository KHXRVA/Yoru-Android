// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

public abstract class TLGen_InputWebFileLocation extends TLObject {
    public static TLGen_InputWebFileLocation TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        return TLdeserialize("InputWebFileLocation", fromConstructor(constructor), stream, constructor, exception);
    }

    private static TLGen_InputWebFileLocation fromConstructor(int constructor) {
        switch (constructor) {
            case TLGen_InputWebFileLocation_inputWebFileGeoPointLocation.constructor:
                return new TLGen_InputWebFileLocation_inputWebFileGeoPointLocation();
            case TLGen_InputWebFileLocation_inputWebFileLocation.constructor:
                return new TLGen_InputWebFileLocation_inputWebFileLocation();
        }
        return null;
    }
}
