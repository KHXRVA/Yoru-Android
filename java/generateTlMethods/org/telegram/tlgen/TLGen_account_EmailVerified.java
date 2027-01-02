// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

public abstract class TLGen_account_EmailVerified extends TLObject {
    public static TLGen_account_EmailVerified TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        return TLdeserialize("account.EmailVerified", fromConstructor(constructor), stream, constructor, exception);
    }

    private static TLGen_account_EmailVerified fromConstructor(int constructor) {
        switch (constructor) {
            case TLGen_account_EmailVerified_emailVerified.constructor:
                return new TLGen_account_EmailVerified_emailVerified();
            case TLGen_account_EmailVerified_emailVerifiedLogin.constructor:
                return new TLGen_account_EmailVerified_emailVerifiedLogin();
        }
        return null;
    }
}
