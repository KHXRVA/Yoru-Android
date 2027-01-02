// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

public final class TLGen_EmailVerifyPurpose_emailVerifyPurposeLoginSetup extends TLGen_EmailVerifyPurpose {
    public static final int constructor = 0x4345be73;

    public String phone_number;
    public String phone_code_hash;

    @Override
    public String getName() {
        return "emailVerifyPurposeLoginSetup";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        phone_number = stream.readString(exception);
        phone_code_hash = stream.readString(exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeString(phone_number);
        stream.writeString(phone_code_hash);
    }
}
