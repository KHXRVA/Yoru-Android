// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.OutputSerializedData;

public final class TLGen_InputCheckPasswordSRP_inputCheckPasswordEmpty extends TLGen_InputCheckPasswordSRP {
    public static final int constructor = 0x9880f658;

    @Override
    public String getName() {
        return "inputCheckPasswordEmpty";
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
    }
}
