// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;

public final class TLMethod_account_getPasswordSettings extends TLMethod<TLGen_account_PasswordSettings> {
    public static final int constructor = 0x9cd4eaf9;

    public TLGen_InputCheckPasswordSRP password;

    @Override
    public String getName() {
        return "account.getPasswordSettings";
    }

    @Override
    public TLGen_account_PasswordSettings deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLGen_account_PasswordSettings.TLdeserialize(stream, constructor, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        password.serializeToStream(stream);
    }
}
