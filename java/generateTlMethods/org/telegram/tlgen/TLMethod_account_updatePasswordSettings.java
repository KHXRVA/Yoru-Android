// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLEnumObject;
import org.telegram.tgnet.TLMethod;

public final class TLMethod_account_updatePasswordSettings extends TLMethod<TLEnumObject<TLGen_Bool>> {
    public static final int constructor = 0xa59b102f;

    public TLGen_InputCheckPasswordSRP password;
    public TLGen_account_PasswordInputSettings new_settings;

    @Override
    public String getName() {
        return "account.updatePasswordSettings";
    }

    @Override
    public TLEnumObject<TLGen_Bool> deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLEnumObject.TLdeserialize(stream, constructor, exception, TLGen_Bool::TLdeserialize);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        password.serializeToStream(stream);
        new_settings.serializeToStream(stream);
    }
}
