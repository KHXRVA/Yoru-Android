// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

public abstract class TLGen_SecureFile extends TLObject {
    public static TLGen_SecureFile TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        return TLdeserialize("SecureFile", fromConstructor(constructor), stream, constructor, exception);
    }

    private static TLGen_SecureFile fromConstructor(int constructor) {
        switch (constructor) {
            case TLGen_SecureFile_secureFile.constructor:
                return new TLGen_SecureFile_secureFile();
            case TLGen_SecureFile_secureFile_layer142.constructor:
                return new TLGen_SecureFile_secureFile_layer142();
            case TLGen_SecureFile_secureFileEmpty.constructor:
                return new TLGen_SecureFile_secureFileEmpty();
        }
        return null;
    }
}
