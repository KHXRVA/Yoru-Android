// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.OutputSerializedData;

public final class TLGen_StarGiftAttributeRarity_starGiftAttributeRarityEpic extends TLGen_StarGiftAttributeRarity {
    public static final int constructor = 0x78fbf3a8;

    @Override
    public String getName() {
        return "starGiftAttributeRarityEpic";
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
    }
}
