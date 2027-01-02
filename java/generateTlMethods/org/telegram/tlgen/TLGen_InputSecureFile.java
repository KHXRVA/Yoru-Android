// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

public abstract class TLGen_InputSecureFile extends TLObject {
    public static TLGen_InputSecureFile TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        return TLdeserialize("InputSecureFile", fromConstructor(constructor), stream, constructor, exception);
    }

    private static TLGen_InputSecureFile fromConstructor(int constructor) {
        switch (constructor) {
            case TLGen_InputSecureFile_inputSecureFile.constructor:
                return new TLGen_InputSecureFile_inputSecureFile();
            case TLGen_InputSecureFile_inputSecureFileUploaded.constructor:
                return new TLGen_InputSecureFile_inputSecureFileUploaded();
        }
        return null;
    }
}
