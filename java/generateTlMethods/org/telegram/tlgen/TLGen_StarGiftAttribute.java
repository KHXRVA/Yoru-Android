// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.tl.TL_stars;

public abstract class TLGen_StarGiftAttribute extends TLObject {
    public String name;
    public TLGen_StarGiftAttributeRarity rarity;

    public static TLGen_StarGiftAttribute TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        return TLdeserialize("StarGiftAttribute", fromConstructor(constructor), stream, constructor, exception);
    }

    private static TLGen_StarGiftAttribute fromConstructor(int constructor) {
        switch (constructor) {
            case TLGen_StarGiftAttribute_starGiftAttributeBackdrop.constructor:
                return new TLGen_StarGiftAttribute_starGiftAttributeBackdrop();
            case TLGen_StarGiftAttribute_starGiftAttributeBackdrop_layer221.constructor:
                return new TLGen_StarGiftAttribute_starGiftAttributeBackdrop_layer221();
            case TL_stars.starGiftAttributeBackdrop_layer202.constructor:
                return new TL_stars.starGiftAttributeBackdrop_layer202();
            case TLGen_StarGiftAttribute_starGiftAttributeModel.constructor:
                return new TLGen_StarGiftAttribute_starGiftAttributeModel();
            case TLGen_StarGiftAttribute_starGiftAttributeModel_layer221.constructor:
                return new TLGen_StarGiftAttribute_starGiftAttributeModel_layer221();
            case TLGen_StarGiftAttribute_starGiftAttributeOriginalDetails.constructor:
                return new TLGen_StarGiftAttribute_starGiftAttributeOriginalDetails();
            case TLGen_StarGiftAttribute_starGiftAttributeOriginalDetails_layer197.constructor:
                return new TLGen_StarGiftAttribute_starGiftAttributeOriginalDetails_layer197();
            case TLGen_StarGiftAttribute_starGiftAttributePattern.constructor:
                return new TLGen_StarGiftAttribute_starGiftAttributePattern();
            case TLGen_StarGiftAttribute_starGiftAttributePattern_layer221.constructor:
                return new TLGen_StarGiftAttribute_starGiftAttributePattern_layer221();
        }
        return null;
    }
}
