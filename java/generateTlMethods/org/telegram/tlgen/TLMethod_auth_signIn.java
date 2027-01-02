// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;

public final class TLMethod_auth_signIn extends TLMethod<TLGen_auth_Authorization> {
    public static final int constructor = 0x8d52a951;

    private int flags;
    public boolean auto_code_entry;
    public String phone_number;
    public String phone_code_hash;
    public String phone_code;
    public TLGen_EmailVerification email_verification;

    @Override
    public String getName() {
        return "auth.signIn";
    }

    @Override
    public TLGen_auth_Authorization deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLGen_auth_Authorization.TLdeserialize(stream, constructor, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_2, auto_code_entry);
        flags = setFlag(flags, FLAG_0, phone_code != null);
        flags = setFlag(flags, FLAG_1, email_verification != null);
        stream.writeInt32(flags);
        stream.writeString(phone_number);
        stream.writeString(phone_code_hash);
        if (hasFlag(flags, FLAG_0)) {
            stream.writeString(phone_code);
        }
        if (hasFlag(flags, FLAG_1)) {
            email_verification.serializeToStream(stream);
        }
    }
}
