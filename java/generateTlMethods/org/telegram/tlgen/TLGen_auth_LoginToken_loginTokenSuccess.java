// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

public final class TLGen_auth_LoginToken_loginTokenSuccess extends TLGen_auth_LoginToken {
    public static final int constructor = 0x390d5c5e;

    public TLGen_auth_Authorization authorization;

    @Override
    public String getName() {
        return "auth.loginTokenSuccess";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        authorization = TLGen_auth_Authorization.TLdeserialize(stream, stream.readInt32(exception), exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        authorization.serializeToStream(stream);
    }
}
