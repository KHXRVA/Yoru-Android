// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;

public final class TLMethod_auth_checkPaidAuth extends TLMethod<TLGen_auth_SentCode> {
    public static final int constructor = 0x56e59f9c;

    public String phone_number;
    public String phone_code_hash;
    public long form_id;

    @Override
    public String getName() {
        return "auth.checkPaidAuth";
    }

    @Override
    public TLGen_auth_SentCode deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLGen_auth_SentCode.TLdeserialize(stream, constructor, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeString(phone_number);
        stream.writeString(phone_code_hash);
        stream.writeInt64(form_id);
    }
}
