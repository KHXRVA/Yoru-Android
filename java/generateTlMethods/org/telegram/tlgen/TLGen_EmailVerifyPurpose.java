// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

public abstract class TLGen_EmailVerifyPurpose extends TLObject {
    public static TLGen_EmailVerifyPurpose TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        return TLdeserialize("EmailVerifyPurpose", fromConstructor(constructor), stream, constructor, exception);
    }

    private static TLGen_EmailVerifyPurpose fromConstructor(int constructor) {
        switch (constructor) {
            case TLGen_EmailVerifyPurpose_emailVerifyPurposeLoginChange.constructor:
                return new TLGen_EmailVerifyPurpose_emailVerifyPurposeLoginChange();
            case TLGen_EmailVerifyPurpose_emailVerifyPurposeLoginSetup.constructor:
                return new TLGen_EmailVerifyPurpose_emailVerifyPurposeLoginSetup();
            case TLGen_EmailVerifyPurpose_emailVerifyPurposePassport.constructor:
                return new TLGen_EmailVerifyPurpose_emailVerifyPurposePassport();
        }
        return null;
    }
}
