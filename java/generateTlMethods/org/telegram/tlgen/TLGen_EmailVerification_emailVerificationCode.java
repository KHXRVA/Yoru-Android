// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

public final class TLGen_EmailVerification_emailVerificationCode extends TLGen_EmailVerification {
    public static final int constructor = 0x922e55a9;

    public String code;

    @Override
    public String getName() {
        return "emailVerificationCode";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        code = stream.readString(exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeString(code);
    }
}
