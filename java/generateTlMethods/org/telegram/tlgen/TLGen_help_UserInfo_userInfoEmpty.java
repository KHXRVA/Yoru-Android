// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.OutputSerializedData;

public final class TLGen_help_UserInfo_userInfoEmpty extends TLGen_help_UserInfo {
    public static final int constructor = 0xf3ae2eed;

    @Override
    public String getName() {
        return "help.userInfoEmpty";
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
    }
}
