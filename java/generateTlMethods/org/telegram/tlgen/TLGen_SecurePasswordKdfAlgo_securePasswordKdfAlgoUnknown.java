// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.OutputSerializedData;

public final class TLGen_SecurePasswordKdfAlgo_securePasswordKdfAlgoUnknown extends TLGen_SecurePasswordKdfAlgo {
    public static final int constructor = 0x4a8537;

    @Override
    public String getName() {
        return "securePasswordKdfAlgoUnknown";
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
    }
}
