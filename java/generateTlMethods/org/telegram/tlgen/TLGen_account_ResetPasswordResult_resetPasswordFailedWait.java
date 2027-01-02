// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

public final class TLGen_account_ResetPasswordResult_resetPasswordFailedWait extends TLGen_account_ResetPasswordResult {
    public static final int constructor = 0xe3779861;

    public int retry_date;

    @Override
    public String getName() {
        return "account.resetPasswordFailedWait";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        retry_date = stream.readInt32(exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeInt32(retry_date);
    }
}
