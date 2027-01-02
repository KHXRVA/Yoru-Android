// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;

public final class TLMethod_auth_requestPasswordRecovery extends TLMethod<TLGen_auth_PasswordRecovery> {
    public static final int constructor = 0xd897bc66;

    @Override
    public String getName() {
        return "auth.requestPasswordRecovery";
    }

    @Override
    public TLGen_auth_PasswordRecovery deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLGen_auth_PasswordRecovery.TLdeserialize(stream, constructor, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
    }
}
