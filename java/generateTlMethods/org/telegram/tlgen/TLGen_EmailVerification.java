// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

public abstract class TLGen_EmailVerification extends TLObject {
    public static TLGen_EmailVerification TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        return TLdeserialize("EmailVerification", fromConstructor(constructor), stream, constructor, exception);
    }

    private static TLGen_EmailVerification fromConstructor(int constructor) {
        switch (constructor) {
            case TLGen_EmailVerification_emailVerificationApple.constructor:
                return new TLGen_EmailVerification_emailVerificationApple();
            case TLGen_EmailVerification_emailVerificationCode.constructor:
                return new TLGen_EmailVerification_emailVerificationCode();
            case TLGen_EmailVerification_emailVerificationGoogle.constructor:
                return new TLGen_EmailVerification_emailVerificationGoogle();
        }
        return null;
    }
}
