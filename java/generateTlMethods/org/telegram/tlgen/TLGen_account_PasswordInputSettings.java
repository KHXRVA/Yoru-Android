// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

public final class TLGen_account_PasswordInputSettings extends TLObject {
    public static final int constructor = 0xc23727c9;

    public int flags;
    public TLGen_PasswordKdfAlgo new_algo;
    public byte[] new_password_hash;
    public String hint;
    public String email;
    public TLGen_SecureSecretSettings new_secure_settings;

    public static TLGen_account_PasswordInputSettings TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        final TLGen_account_PasswordInputSettings result = TLGen_account_PasswordInputSettings.constructor != constructor ? null : new TLGen_account_PasswordInputSettings();
        return TLdeserialize("account.passwordInputSettings", result, stream, constructor, exception);
    }

    @Override
    public String getName() {
        return "account.passwordInputSettings";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        flags = stream.readInt32(exception);
        if (hasFlag(flags, FLAG_0)) {
            new_algo = TLGen_PasswordKdfAlgo.TLdeserialize(stream, stream.readInt32(exception), exception);
            new_password_hash = stream.readByteArray(exception);
            hint = stream.readString(exception);
        }
        if (hasFlag(flags, FLAG_1)) {
            email = stream.readString(exception);
        }
        if (hasFlag(flags, FLAG_2)) {
            new_secure_settings = TLGen_SecureSecretSettings.TLdeserialize(stream, stream.readInt32(exception), exception);
        }
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeInt32(flags);
        if (hasFlag(flags, FLAG_0)) {
            new_algo.serializeToStream(stream);
            stream.writeByteArray(new_password_hash);
            stream.writeString(hint);
        }
        if (hasFlag(flags, FLAG_1)) {
            stream.writeString(email);
        }
        if (hasFlag(flags, FLAG_2)) {
            new_secure_settings.serializeToStream(stream);
        }
    }
}
