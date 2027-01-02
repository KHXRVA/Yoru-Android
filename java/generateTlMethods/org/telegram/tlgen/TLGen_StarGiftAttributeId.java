// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

public abstract class TLGen_StarGiftAttributeId extends TLObject {
    public long document_id;
    public int backdrop_id;

    public static TLGen_StarGiftAttributeId TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        return TLdeserialize("StarGiftAttributeId", fromConstructor(constructor), stream, constructor, exception);
    }

    private static TLGen_StarGiftAttributeId fromConstructor(int constructor) {
        switch (constructor) {
            case TLGen_StarGiftAttributeId_starGiftAttributeIdBackdrop.constructor:
                return new TLGen_StarGiftAttributeId_starGiftAttributeIdBackdrop();
            case TLGen_StarGiftAttributeId_starGiftAttributeIdModel.constructor:
                return new TLGen_StarGiftAttributeId_starGiftAttributeIdModel();
            case TLGen_StarGiftAttributeId_starGiftAttributeIdPattern.constructor:
                return new TLGen_StarGiftAttributeId_starGiftAttributeIdPattern();
        }
        return null;
    }
}
