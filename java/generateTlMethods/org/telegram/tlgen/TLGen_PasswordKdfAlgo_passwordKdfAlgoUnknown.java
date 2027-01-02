// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.OutputSerializedData;

public final class TLGen_PasswordKdfAlgo_passwordKdfAlgoUnknown extends TLGen_PasswordKdfAlgo {
    public static final int constructor = 0xd45ab096;

    @Override
    public String getName() {
        return "passwordKdfAlgoUnknown";
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
    }
}
