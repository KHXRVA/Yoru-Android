// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;

public final class TLMethod_account_sendVerifyEmailCode extends TLMethod<TLGen_account_SentEmailCode> {
    public static final int constructor = 0x98e037bb;

    public TLGen_EmailVerifyPurpose purpose;
    public String email;

    @Override
    public String getName() {
        return "account.sendVerifyEmailCode";
    }

    @Override
    public TLGen_account_SentEmailCode deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLGen_account_SentEmailCode.TLdeserialize(stream, constructor, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        purpose.serializeToStream(stream);
        stream.writeString(email);
    }
}
