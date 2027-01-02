// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

public abstract class TLGen_auth_LoginToken extends TLObject {
    public static TLGen_auth_LoginToken TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        return TLdeserialize("auth.LoginToken", fromConstructor(constructor), stream, constructor, exception);
    }

    private static TLGen_auth_LoginToken fromConstructor(int constructor) {
        switch (constructor) {
            case TLGen_auth_LoginToken_loginToken.constructor:
                return new TLGen_auth_LoginToken_loginToken();
            case TLGen_auth_LoginToken_loginTokenMigrateTo.constructor:
                return new TLGen_auth_LoginToken_loginTokenMigrateTo();
            case TLGen_auth_LoginToken_loginTokenSuccess.constructor:
                return new TLGen_auth_LoginToken_loginTokenSuccess();
        }
        return null;
    }
}
