// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;

public final class TLMethod_account_getPasskeys extends TLMethod<TLGen_account_Passkeys> {
    public static final int constructor = 0xea1f0c52;

    @Override
    public String getName() {
        return "account.getPasskeys";
    }

    @Override
    public TLGen_account_Passkeys deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLGen_account_Passkeys.TLdeserialize(stream, constructor, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
    }
}
