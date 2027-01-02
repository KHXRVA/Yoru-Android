// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

public abstract class TLGen_PageListItem extends TLObject {
    public boolean checkbox;
    public boolean checked;

    public static TLGen_PageListItem TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        return TLdeserialize("PageListItem", fromConstructor(constructor), stream, constructor, exception);
    }

    private static TLGen_PageListItem fromConstructor(int constructor) {
        switch (constructor) {
            case TLGen_PageListItem_pageListItemBlocks.constructor:
                return new TLGen_PageListItem_pageListItemBlocks();
            case TLGen_PageListItem_pageListItemBlocks_layer226.constructor:
                return new TLGen_PageListItem_pageListItemBlocks_layer226();
            case TLGen_PageListItem_pageListItemText.constructor:
                return new TLGen_PageListItem_pageListItemText();
            case TLGen_PageListItem_pageListItemText_layer226.constructor:
                return new TLGen_PageListItem_pageListItemText_layer226();
        }
        return null;
    }
}
