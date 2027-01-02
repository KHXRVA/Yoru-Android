// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

public abstract class TLGen_SecureValueError extends TLObject {
    public static TLGen_SecureValueError TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        return TLdeserialize("SecureValueError", fromConstructor(constructor), stream, constructor, exception);
    }

    private static TLGen_SecureValueError fromConstructor(int constructor) {
        switch (constructor) {
            case TLGen_SecureValueError_secureValueError.constructor:
                return new TLGen_SecureValueError_secureValueError();
            case TLGen_SecureValueError_secureValueErrorData.constructor:
                return new TLGen_SecureValueError_secureValueErrorData();
            case TLGen_SecureValueError_secureValueErrorFile.constructor:
                return new TLGen_SecureValueError_secureValueErrorFile();
            case TLGen_SecureValueError_secureValueErrorFiles.constructor:
                return new TLGen_SecureValueError_secureValueErrorFiles();
            case TLGen_SecureValueError_secureValueErrorFrontSide.constructor:
                return new TLGen_SecureValueError_secureValueErrorFrontSide();
            case TLGen_SecureValueError_secureValueErrorReverseSide.constructor:
                return new TLGen_SecureValueError_secureValueErrorReverseSide();
            case TLGen_SecureValueError_secureValueErrorSelfie.constructor:
                return new TLGen_SecureValueError_secureValueErrorSelfie();
            case TLGen_SecureValueError_secureValueErrorTranslationFile.constructor:
                return new TLGen_SecureValueError_secureValueErrorTranslationFile();
            case TLGen_SecureValueError_secureValueErrorTranslationFiles.constructor:
                return new TLGen_SecureValueError_secureValueErrorTranslationFiles();
        }
        return null;
    }
}
