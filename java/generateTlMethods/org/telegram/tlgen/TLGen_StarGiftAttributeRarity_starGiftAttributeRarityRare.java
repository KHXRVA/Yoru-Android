// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.OutputSerializedData;

public final class TLGen_StarGiftAttributeRarity_starGiftAttributeRarityRare extends TLGen_StarGiftAttributeRarity {
    public static final int constructor = 0xf08d516b;

    @Override
    public String getName() {
        return "starGiftAttributeRarityRare";
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
    }
}
