// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

public final class TLGen_SecurePlainData_securePlainPhone extends TLGen_SecurePlainData {
    public static final int constructor = 0x7d6099dd;

    public String phone;

    @Override
    public String getName() {
        return "securePlainPhone";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        phone = stream.readString(exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeString(phone);
    }
}
