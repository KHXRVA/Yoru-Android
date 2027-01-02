// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;

public final class TLMethod_auth_checkPassword extends TLMethod<TLGen_auth_Authorization> {
    public static final int constructor = 0xd18b4d16;

    public TLGen_InputCheckPasswordSRP password;

    @Override
    public String getName() {
        return "auth.checkPassword";
    }

    @Override
    public TLGen_auth_Authorization deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLGen_auth_Authorization.TLdeserialize(stream, constructor, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        password.serializeToStream(stream);
    }
}
