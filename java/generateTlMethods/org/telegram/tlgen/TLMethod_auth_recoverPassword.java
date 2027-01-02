// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;

public final class TLMethod_auth_recoverPassword extends TLMethod<TLGen_auth_Authorization> {
    public static final int constructor = 0x37096c70;

    private int flags;
    public String code;
    public TLGen_account_PasswordInputSettings new_settings;

    @Override
    public String getName() {
        return "auth.recoverPassword";
    }

    @Override
    public TLGen_auth_Authorization deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLGen_auth_Authorization.TLdeserialize(stream, constructor, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_0, new_settings != null);
        stream.writeInt32(flags);
        stream.writeString(code);
        if (hasFlag(flags, FLAG_0)) {
            new_settings.serializeToStream(stream);
        }
    }
}
