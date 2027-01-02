// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;

public final class TLMethod_account_verifyEmail extends TLMethod<TLGen_account_EmailVerified> {
    public static final int constructor = 0x32da4cf;

    public TLGen_EmailVerifyPurpose purpose;
    public TLGen_EmailVerification verification;

    @Override
    public String getName() {
        return "account.verifyEmail";
    }

    @Override
    public TLGen_account_EmailVerified deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLGen_account_EmailVerified.TLdeserialize(stream, constructor, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        purpose.serializeToStream(stream);
        verification.serializeToStream(stream);
    }
}
