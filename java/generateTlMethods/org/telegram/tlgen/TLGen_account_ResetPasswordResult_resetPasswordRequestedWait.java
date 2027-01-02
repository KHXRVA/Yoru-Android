// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

public final class TLGen_account_ResetPasswordResult_resetPasswordRequestedWait extends TLGen_account_ResetPasswordResult {
    public static final int constructor = 0xe9effc7d;

    public int until_date;

    @Override
    public String getName() {
        return "account.resetPasswordRequestedWait";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        until_date = stream.readInt32(exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeInt32(until_date);
    }
}
