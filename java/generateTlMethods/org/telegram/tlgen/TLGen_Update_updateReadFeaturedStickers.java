// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.OutputSerializedData;

public final class TLGen_Update_updateReadFeaturedStickers extends TLGen_Update {
    public static final int constructor = 0x571d2742;

    @Override
    public String getName() {
        return "updateReadFeaturedStickers";
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
    }
}
