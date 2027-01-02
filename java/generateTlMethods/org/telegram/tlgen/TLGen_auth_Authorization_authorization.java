// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

public class TLGen_auth_Authorization_authorization extends TLGen_auth_Authorization {
    public static final int constructor = 0x2ea2c0d4;

    int flags;
    public boolean setup_password_required;
    public int otherwise_relogin_days;
    public int tmp_sessions;
    public byte[] future_auth_token;
    public TLGen_User user;

    @Override
    public String getName() {
        return "auth.authorization";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        flags = stream.readInt32(exception);
        setup_password_required = hasFlag(flags, FLAG_1);
        if (hasFlag(flags, FLAG_1)) {
            otherwise_relogin_days = stream.readInt32(exception);
        }
        if (hasFlag(flags, FLAG_0)) {
            tmp_sessions = stream.readInt32(exception);
        }
        if (hasFlag(flags, FLAG_2)) {
            future_auth_token = stream.readByteArray(exception);
        }
        user = TLGen_User.TLdeserialize(stream, stream.readInt32(exception), exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_1, setup_password_required);
        stream.writeInt32(flags);
        if (hasFlag(flags, FLAG_1)) {
            stream.writeInt32(otherwise_relogin_days);
        }
        if (hasFlag(flags, FLAG_0)) {
            stream.writeInt32(tmp_sessions);
        }
        if (hasFlag(flags, FLAG_2)) {
            stream.writeByteArray(future_auth_token);
        }
        user.serializeToStream(stream);
    }
}
