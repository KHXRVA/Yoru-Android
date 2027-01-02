// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;

public final class TLMethod_auth_resendCode extends TLMethod<TLGen_auth_SentCode> {
    public static final int constructor = 0xcae47523;

    private int flags;
    public String phone_number;
    public String phone_code_hash;
    public String reason;

    @Override
    public String getName() {
        return "auth.resendCode";
    }

    @Override
    public TLGen_auth_SentCode deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLGen_auth_SentCode.TLdeserialize(stream, constructor, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_0, reason != null);
        stream.writeInt32(flags);
        stream.writeString(phone_number);
        stream.writeString(phone_code_hash);
        if (hasFlag(flags, FLAG_0)) {
            stream.writeString(reason);
        }
    }
}
