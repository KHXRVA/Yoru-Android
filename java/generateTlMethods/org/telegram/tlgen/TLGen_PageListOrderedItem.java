// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.tl.TL_iv;

public abstract class TLGen_PageListOrderedItem extends TLObject {
    public int flags;
    public boolean checkbox;
    public boolean checked;
    public String num;
    public int value;

    public static TLGen_PageListOrderedItem TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        return TLdeserialize("PageListOrderedItem", fromConstructor(constructor), stream, constructor, exception);
    }

    private static TLGen_PageListOrderedItem fromConstructor(int constructor) {
        switch (constructor) {
            case TLGen_PageListOrderedItem_pageListOrderedItemBlocks.constructor:
                return new TLGen_PageListOrderedItem_pageListOrderedItemBlocks();
            case TL_iv.TL_pageListOrderedItemBlocks_layer226.constructor:
                return new TL_iv.TL_pageListOrderedItemBlocks_layer226();
            case TLGen_PageListOrderedItem_pageListOrderedItemText.constructor:
                return new TLGen_PageListOrderedItem_pageListOrderedItemText();
            case TL_iv.TL_pageListOrderedItemText_layer226.constructor:
                return new TL_iv.TL_pageListOrderedItemText_layer226();
        }
        return null;
    }
}
