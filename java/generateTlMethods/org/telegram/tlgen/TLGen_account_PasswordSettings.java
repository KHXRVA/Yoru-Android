// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

public final class TLGen_account_PasswordSettings extends TLObject {
    public static final int constructor = 0x9a5c33e5;

    private int flags;
    public String email;
    public TLGen_SecureSecretSettings secure_settings;

    public static TLGen_account_PasswordSettings TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        final TLGen_account_PasswordSettings result = TLGen_account_PasswordSettings.constructor != constructor ? null : new TLGen_account_PasswordSettings();
        return TLdeserialize("account.passwordSettings", result, stream, constructor, exception);
    }

    @Override
    public String getName() {
        return "account.passwordSettings";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        flags = stream.readInt32(exception);
        if (hasFlag(flags, FLAG_0)) {
            email = stream.readString(exception);
        }
        if (hasFlag(flags, FLAG_1)) {
            secure_settings = TLGen_SecureSecretSettings.TLdeserialize(stream, stream.readInt32(exception), exception);
        }
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeInt32(flags);
        if (hasFlag(flags, FLAG_0)) {
            stream.writeString(email);
        }
        if (hasFlag(flags, FLAG_1)) {
            secure_settings.serializeToStream(stream);
        }
    }
}
