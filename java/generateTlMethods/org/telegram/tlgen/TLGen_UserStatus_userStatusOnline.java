// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

public final class TLGen_UserStatus_userStatusOnline extends TLGen_UserStatus {
    public static final int constructor = 0xedb93949;

    @Override
    public String getName() {
        return "userStatusOnline";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        expires = stream.readInt32(exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeInt32(expires);
    }
}
