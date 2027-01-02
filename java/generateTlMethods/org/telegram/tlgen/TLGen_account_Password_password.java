// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

public class TLGen_account_Password_password extends TLGen_account_Password {
    public static final int constructor = 0x957b50fb;

    int flags;

    @Override
    public String getName() {
        return "account.password";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        flags = stream.readInt32(exception);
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
        if (hasFlag(flags, FLAG_6)) {
            login_email_pattern = stream.readString(exception);
        }
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_0, has_recovery);
        flags = setFlag(flags, FLAG_1, has_secure_values);
        flags = setFlag(flags, FLAG_2, has_password);
        stream.writeInt32(flags);
        if (hasFlag(flags, FLAG_2)) {
            current_algo.serializeToStream(stream);
            stream.writeByteArray(srp_B);
            stream.writeInt64(srp_id);
        }
        if (hasFlag(flags, FLAG_3)) {
            stream.writeString(hint);
        }
        if (hasFlag(flags, FLAG_4)) {
            stream.writeString(email_unconfirmed_pattern);
        }
        new_algo.serializeToStream(stream);
        new_secure_algo.serializeToStream(stream);
        stream.writeByteArray(secure_random);
        if (hasFlag(flags, FLAG_5)) {
            stream.writeInt32(pending_reset_date);
        }
        if (hasFlag(flags, FLAG_6)) {
            stream.writeString(login_email_pattern);
        }
    }
}
