// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

public final class TLGen_SecurePlainData_securePlainEmail extends TLGen_SecurePlainData {
    public static final int constructor = 0x21ec5a5f;

    public String email;

    @Override
    public String getName() {
        return "securePlainEmail";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        email = stream.readString(exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeString(email);
    }
}
