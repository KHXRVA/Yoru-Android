// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;

public final class TLMethod_account_sendChangePhoneCode extends TLMethod<TLGen_auth_SentCode> {
    public static final int constructor = 0x82574ae5;

    public String phone_number;
    public TLGen_CodeSettings settings;

    @Override
    public String getName() {
        return "account.sendChangePhoneCode";
    }

    @Override
    public TLGen_auth_SentCode deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLGen_auth_SentCode.TLdeserialize(stream, constructor, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeString(phone_number);
        settings.serializeToStream(stream);
    }
}
