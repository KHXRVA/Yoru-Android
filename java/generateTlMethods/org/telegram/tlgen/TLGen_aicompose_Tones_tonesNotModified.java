// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.OutputSerializedData;

public final class TLGen_aicompose_Tones_tonesNotModified extends TLGen_aicompose_Tones {
    public static final int constructor = 0xc1f46103;

    @Override
    public String getName() {
        return "aicompose.tonesNotModified";
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
    }
}
