// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;

public final class TLMethod_account_initPasskeyRegistration extends TLMethod<TLGen_account_PasskeyRegistrationOptions> {
    public static final int constructor = 0x429547e8;

    @Override
    public String getName() {
        return "account.initPasskeyRegistration";
    }

    @Override
    public TLGen_account_PasskeyRegistrationOptions deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLGen_account_PasskeyRegistrationOptions.TLdeserialize(stream, constructor, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
    }
}
