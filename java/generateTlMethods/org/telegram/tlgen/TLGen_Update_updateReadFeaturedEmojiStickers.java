// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.OutputSerializedData;

public final class TLGen_Update_updateReadFeaturedEmojiStickers extends TLGen_Update {
    public static final int constructor = 0xfb4c496c;

    @Override
    public String getName() {
        return "updateReadFeaturedEmojiStickers";
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
    }
}
