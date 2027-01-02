// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

public abstract class TLGen_InputCheckPasswordSRP extends TLObject {
    public static TLGen_InputCheckPasswordSRP TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        return TLdeserialize("InputCheckPasswordSRP", fromConstructor(constructor), stream, constructor, exception);
    }

    private static TLGen_InputCheckPasswordSRP fromConstructor(int constructor) {
        switch (constructor) {
            case TLGen_InputCheckPasswordSRP_inputCheckPasswordEmpty.constructor:
                return new TLGen_InputCheckPasswordSRP_inputCheckPasswordEmpty();
            case TLGen_InputCheckPasswordSRP_inputCheckPasswordSRP.constructor:
                return new TLGen_InputCheckPasswordSRP_inputCheckPasswordSRP();
        }
        return null;
    }
}
