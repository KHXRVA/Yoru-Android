// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.OutputSerializedData;

public final class TLGen_Update_updateFavedStickers extends TLGen_Update {
    public static final int constructor = 0xe511996d;

    @Override
    public String getName() {
        return "updateFavedStickers";
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
    }
}
