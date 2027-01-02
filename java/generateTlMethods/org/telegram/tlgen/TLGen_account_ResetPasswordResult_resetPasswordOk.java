// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.OutputSerializedData;

public final class TLGen_account_ResetPasswordResult_resetPasswordOk extends TLGen_account_ResetPasswordResult {
    public static final int constructor = 0xe926d63e;

    @Override
    public String getName() {
        return "account.resetPasswordOk";
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
    }
}
