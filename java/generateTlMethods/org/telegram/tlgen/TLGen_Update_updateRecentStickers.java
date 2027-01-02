// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.OutputSerializedData;

public final class TLGen_Update_updateRecentStickers extends TLGen_Update {
    public static final int constructor = 0x9a422c20;

    @Override
    public String getName() {
        return "updateRecentStickers";
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
    }
}
