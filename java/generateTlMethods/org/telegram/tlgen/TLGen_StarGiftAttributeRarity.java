// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

public abstract class TLGen_StarGiftAttributeRarity extends TLObject {
    public static TLGen_StarGiftAttributeRarity TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        return TLdeserialize("StarGiftAttributeRarity", fromConstructor(constructor), stream, constructor, exception);
    }

    private static TLGen_StarGiftAttributeRarity fromConstructor(int constructor) {
        switch (constructor) {
            case TLGen_StarGiftAttributeRarity_starGiftAttributeRarity.constructor:
                return new TLGen_StarGiftAttributeRarity_starGiftAttributeRarity();
            case TLGen_StarGiftAttributeRarity_starGiftAttributeRarityEpic.constructor:
                return new TLGen_StarGiftAttributeRarity_starGiftAttributeRarityEpic();
            case TLGen_StarGiftAttributeRarity_starGiftAttributeRarityLegendary.constructor:
                return new TLGen_StarGiftAttributeRarity_starGiftAttributeRarityLegendary();
            case TLGen_StarGiftAttributeRarity_starGiftAttributeRarityRare.constructor:
                return new TLGen_StarGiftAttributeRarity_starGiftAttributeRarityRare();
            case TLGen_StarGiftAttributeRarity_starGiftAttributeRarityUncommon.constructor:
                return new TLGen_StarGiftAttributeRarity_starGiftAttributeRarityUncommon();
        }
        return null;
    }
}
