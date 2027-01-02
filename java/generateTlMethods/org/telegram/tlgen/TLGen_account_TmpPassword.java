// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

public final class TLGen_account_TmpPassword extends TLObject {
    public static final int constructor = 0xdb64fd34;

    public byte[] tmp_password;
    public int valid_until;

    public static TLGen_account_TmpPassword TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        final TLGen_account_TmpPassword result = TLGen_account_TmpPassword.constructor != constructor ? null : new TLGen_account_TmpPassword();
        return TLdeserialize("account.tmpPassword", result, stream, constructor, exception);
    }

    @Override
    public String getName() {
        return "account.tmpPassword";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        tmp_password = stream.readByteArray(exception);
        valid_until = stream.readInt32(exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeByteArray(tmp_password);
        stream.writeInt32(valid_until);
    }
}
