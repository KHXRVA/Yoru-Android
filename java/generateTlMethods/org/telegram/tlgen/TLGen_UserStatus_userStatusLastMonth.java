// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

public class TLGen_UserStatus_userStatusLastMonth extends TLGen_UserStatus {
    public static final int constructor = 0x65899777;

    int flags;

    @Override
    public String getName() {
        return "userStatusLastMonth";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        flags = stream.readInt32(exception);
        by_me = hasFlag(flags, FLAG_0);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_0, by_me);
        stream.writeInt32(flags);
    }
}
