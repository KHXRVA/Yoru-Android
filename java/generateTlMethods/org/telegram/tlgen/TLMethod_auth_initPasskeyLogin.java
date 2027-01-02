// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;

public final class TLMethod_auth_initPasskeyLogin extends TLMethod<TLGen_auth_PasskeyLoginOptions> {
    public static final int constructor = 0x518ad0b7;

    public int api_id;
    public String api_hash;

    @Override
    public String getName() {
        return "auth.initPasskeyLogin";
    }

    @Override
    public TLGen_auth_PasskeyLoginOptions deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLGen_auth_PasskeyLoginOptions.TLdeserialize(stream, constructor, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeInt32(api_id);
        stream.writeString(api_hash);
    }
}
