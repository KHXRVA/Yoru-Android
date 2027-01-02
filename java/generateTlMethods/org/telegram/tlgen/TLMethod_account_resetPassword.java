// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;

public final class TLMethod_account_resetPassword extends TLMethod<TLGen_account_ResetPasswordResult> {
    public static final int constructor = 0x9308ce1b;

    @Override
    public String getName() {
        return "account.resetPassword";
    }

    @Override
    public TLGen_account_ResetPasswordResult deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLGen_account_ResetPasswordResult.TLdeserialize(stream, constructor, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
    }
}
