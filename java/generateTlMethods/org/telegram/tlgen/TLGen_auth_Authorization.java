// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

public abstract class TLGen_auth_Authorization extends TLObject {
    public static TLGen_auth_Authorization TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        return TLdeserialize("auth.Authorization", fromConstructor(constructor), stream, constructor, exception);
    }

    private static TLGen_auth_Authorization fromConstructor(int constructor) {
        switch (constructor) {
            case TLGen_auth_Authorization_authorization.constructor:
                return new TLGen_auth_Authorization_authorization();
            case TLGen_auth_Authorization_authorization_layer151.constructor:
                return new TLGen_auth_Authorization_authorization_layer151();
            case TLGen_auth_Authorization_authorizationSignUpRequired.constructor:
                return new TLGen_auth_Authorization_authorizationSignUpRequired();
        }
        return null;
    }
}
