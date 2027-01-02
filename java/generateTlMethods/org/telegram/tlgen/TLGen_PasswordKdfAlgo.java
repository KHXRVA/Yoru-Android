// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

public abstract class TLGen_PasswordKdfAlgo extends TLObject {
    public static TLGen_PasswordKdfAlgo TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        return TLdeserialize("PasswordKdfAlgo", fromConstructor(constructor), stream, constructor, exception);
    }

    private static TLGen_PasswordKdfAlgo fromConstructor(int constructor) {
        switch (constructor) {
            case TLGen_PasswordKdfAlgo_passwordKdfAlgoSHA256SHA256PBKDF2HMACSHA512iter100000SHA256ModPow.constructor:
                return new TLGen_PasswordKdfAlgo_passwordKdfAlgoSHA256SHA256PBKDF2HMACSHA512iter100000SHA256ModPow();
            case TLGen_PasswordKdfAlgo_passwordKdfAlgoUnknown.constructor:
                return new TLGen_PasswordKdfAlgo_passwordKdfAlgoUnknown();
        }
        return null;
    }
}
