// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;

public final class TLMethod_account_changePhone extends TLMethod<TLGen_User> {
    public static final int constructor = 0x70c32edb;

    public String phone_number;
    public String phone_code_hash;
    public String phone_code;

    @Override
    public String getName() {
        return "account.changePhone";
    }

    @Override
    public TLGen_User deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLGen_User.TLdeserialize(stream, constructor, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeString(phone_number);
        stream.writeString(phone_code_hash);
        stream.writeString(phone_code);
    }
}
