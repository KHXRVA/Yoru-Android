// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

public abstract class TLGen_SecureRequiredType extends TLObject {
    public static TLGen_SecureRequiredType TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        return TLdeserialize("SecureRequiredType", fromConstructor(constructor), stream, constructor, exception);
    }

    private static TLGen_SecureRequiredType fromConstructor(int constructor) {
        switch (constructor) {
            case TLGen_SecureRequiredType_secureRequiredType.constructor:
                return new TLGen_SecureRequiredType_secureRequiredType();
            case TLGen_SecureRequiredType_secureRequiredTypeOneOf.constructor:
                return new TLGen_SecureRequiredType_secureRequiredTypeOneOf();
        }
        return null;
    }
}
