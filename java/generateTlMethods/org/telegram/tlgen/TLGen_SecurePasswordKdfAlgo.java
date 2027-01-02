// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

public abstract class TLGen_SecurePasswordKdfAlgo extends TLObject {
    public static TLGen_SecurePasswordKdfAlgo TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        return TLdeserialize("SecurePasswordKdfAlgo", fromConstructor(constructor), stream, constructor, exception);
    }

    private static TLGen_SecurePasswordKdfAlgo fromConstructor(int constructor) {
        switch (constructor) {
            case TLGen_SecurePasswordKdfAlgo_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000.constructor:
                return new TLGen_SecurePasswordKdfAlgo_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000();
            case TLGen_SecurePasswordKdfAlgo_securePasswordKdfAlgoSHA512.constructor:
                return new TLGen_SecurePasswordKdfAlgo_securePasswordKdfAlgoSHA512();
            case TLGen_SecurePasswordKdfAlgo_securePasswordKdfAlgoUnknown.constructor:
                return new TLGen_SecurePasswordKdfAlgo_securePasswordKdfAlgoUnknown();
        }
        return null;
    }
}
