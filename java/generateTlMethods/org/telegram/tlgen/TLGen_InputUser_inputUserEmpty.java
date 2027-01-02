// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.OutputSerializedData;

public final class TLGen_InputUser_inputUserEmpty extends TLGen_InputUser {
    public static final int constructor = 0xb98886cf;

    @Override
    public String getName() {
        return "inputUserEmpty";
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
    }
}
