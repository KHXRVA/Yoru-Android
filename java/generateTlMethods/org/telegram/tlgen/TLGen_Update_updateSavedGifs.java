// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.OutputSerializedData;

public final class TLGen_Update_updateSavedGifs extends TLGen_Update {
    public static final int constructor = 0x9375341e;

    @Override
    public String getName() {
        return "updateSavedGifs";
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
    }
}
