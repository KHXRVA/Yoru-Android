// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.OutputSerializedData;

public final class TLGen_InputUser_inputUserSelf extends TLGen_InputUser {
    public static final int constructor = 0xf7c1b13f;

    @Override
    public String getName() {
        return "inputUserSelf";
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
    }
}
