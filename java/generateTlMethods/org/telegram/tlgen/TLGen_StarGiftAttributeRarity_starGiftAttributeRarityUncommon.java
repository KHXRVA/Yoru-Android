// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.OutputSerializedData;

public final class TLGen_StarGiftAttributeRarity_starGiftAttributeRarityUncommon extends TLGen_StarGiftAttributeRarity {
    public static final int constructor = 0xdbce6389;

    @Override
    public String getName() {
        return "starGiftAttributeRarityUncommon";
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
    }
}
