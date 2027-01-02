// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;

public final class TLMethod_account_getTmpPassword extends TLMethod<TLGen_account_TmpPassword> {
    public static final int constructor = 0x449e0b51;

    public TLGen_InputCheckPasswordSRP password;
    public int period;

    @Override
    public String getName() {
        return "account.getTmpPassword";
    }

    @Override
    public TLGen_account_TmpPassword deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLGen_account_TmpPassword.TLdeserialize(stream, constructor, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        password.serializeToStream(stream);
        stream.writeInt32(period);
    }
}
