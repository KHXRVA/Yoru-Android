// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLEnumObject;
import org.telegram.tgnet.TLMethod;

public final class TLMethod_auth_reportMissingCode extends TLMethod<TLEnumObject<TLGen_Bool>> {
    public static final int constructor = 0xcb9deff6;

    public String phone_number;
    public String phone_code_hash;
    public String mnc;

    @Override
    public String getName() {
        return "auth.reportMissingCode";
    }

    @Override
    public TLEnumObject<TLGen_Bool> deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLEnumObject.TLdeserialize(stream, constructor, exception, TLGen_Bool::TLdeserialize);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeString(phone_number);
        stream.writeString(phone_code_hash);
        stream.writeString(mnc);
    }
}
