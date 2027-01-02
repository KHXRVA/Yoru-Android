// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;

public final class TLMethod_auth_resetLoginEmail extends TLMethod<TLGen_auth_SentCode> {
    public static final int constructor = 0x7e960193;

    public String phone_number;
    public String phone_code_hash;

    @Override
    public String getName() {
        return "auth.resetLoginEmail";
    }

    @Override
    public TLGen_auth_SentCode deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLGen_auth_SentCode.TLdeserialize(stream, constructor, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeString(phone_number);
        stream.writeString(phone_code_hash);
    }
}
