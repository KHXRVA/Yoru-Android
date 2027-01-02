// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;

final class TLGen_account_Password_password_layer144 extends TLGen_account_Password_password {
    public static final int constructor = 0x185b184f;

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        flags = stream.readInt32(exception);
        flags &= ~FLAG_6;
        has_recovery = hasFlag(flags, FLAG_0);
        has_secure_values = hasFlag(flags, FLAG_1);
        has_password = hasFlag(flags, FLAG_2);
        if (hasFlag(flags, FLAG_2)) {
            current_algo = TLGen_PasswordKdfAlgo.TLdeserialize(stream, stream.readInt32(exception), exception);
            srp_B = stream.readByteArray(exception);
            srp_id = stream.readInt64(exception);
        }
        if (hasFlag(flags, FLAG_3)) {
            hint = stream.readString(exception);
        }
        if (hasFlag(flags, FLAG_4)) {
            email_unconfirmed_pattern = stream.readString(exception);
        }
        new_algo = TLGen_PasswordKdfAlgo.TLdeserialize(stream, stream.readInt32(exception), exception);
        new_secure_algo = TLGen_SecurePasswordKdfAlgo.TLdeserialize(stream, stream.readInt32(exception), exception);
        secure_random = stream.readByteArray(exception);
        if (hasFlag(flags, FLAG_5)) {
            pending_reset_date = stream.readInt32(exception);
        }
    }
}
