// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;

final class TLGen_auth_Authorization_authorization_layer151 extends TLGen_auth_Authorization_authorization {
    public static final int constructor = 0x33fb7bb8;

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        flags = stream.readInt32(exception);
        flags &= ~FLAG_2;
        setup_password_required = hasFlag(flags, FLAG_1);
        if (hasFlag(flags, FLAG_1)) {
            otherwise_relogin_days = stream.readInt32(exception);
        }
        if (hasFlag(flags, FLAG_0)) {
            tmp_sessions = stream.readInt32(exception);
        }
        user = TLGen_User.TLdeserialize(stream, stream.readInt32(exception), exception);
    }
}
