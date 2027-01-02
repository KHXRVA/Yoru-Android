// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

public abstract class TLGen_InputStickeredMedia extends TLObject {
    public static TLGen_InputStickeredMedia TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        return TLdeserialize("InputStickeredMedia", fromConstructor(constructor), stream, constructor, exception);
    }

    private static TLGen_InputStickeredMedia fromConstructor(int constructor) {
        switch (constructor) {
            case TLGen_InputStickeredMedia_inputStickeredMediaDocument.constructor:
                return new TLGen_InputStickeredMedia_inputStickeredMediaDocument();
            case TLGen_InputStickeredMedia_inputStickeredMediaPhoto.constructor:
                return new TLGen_InputStickeredMedia_inputStickeredMediaPhoto();
        }
        return null;
    }
}
