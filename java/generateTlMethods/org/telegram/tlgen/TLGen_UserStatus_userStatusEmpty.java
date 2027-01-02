// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.OutputSerializedData;

public class TLGen_UserStatus_userStatusEmpty extends TLGen_UserStatus {
    public static final int constructor = 0x9d05049;

    @Override
    public String getName() {
        return "userStatusEmpty";
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
    }
}
