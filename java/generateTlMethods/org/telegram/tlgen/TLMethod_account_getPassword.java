// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;

public final class TLMethod_account_getPassword extends TLMethod<TLGen_account_Password> {
    public static final int constructor = 0x548a30f5;

    @Override
    public String getName() {
        return "account.getPassword";
    }

    @Override
    public TLGen_account_Password deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLGen_account_Password.TLdeserialize(stream, constructor, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
    }
}
