// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

public final class TLGen_auth_PasswordRecovery extends TLObject {
    public static final int constructor = 0x137948a5;

    public String email_pattern;

    public static TLGen_auth_PasswordRecovery TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        final TLGen_auth_PasswordRecovery result = TLGen_auth_PasswordRecovery.constructor != constructor ? null : new TLGen_auth_PasswordRecovery();
        return TLdeserialize("auth.passwordRecovery", result, stream, constructor, exception);
    }

    @Override
    public String getName() {
        return "auth.passwordRecovery";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        email_pattern = stream.readString(exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeString(email_pattern);
    }
}
