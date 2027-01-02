// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;

public final class TLMethod_auth_sendCode extends TLMethod<TLGen_auth_SentCode> {
    public static final int constructor = 0xa677244f;

    public String phone_number;
    public int api_id;
    public String api_hash;
    public TLGen_CodeSettings settings;

    @Override
    public String getName() {
        return "auth.sendCode";
    }

    @Override
    public TLGen_auth_SentCode deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLGen_auth_SentCode.TLdeserialize(stream, constructor, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeString(phone_number);
        stream.writeInt32(api_id);
        stream.writeString(api_hash);
        settings.serializeToStream(stream);
    }
}
