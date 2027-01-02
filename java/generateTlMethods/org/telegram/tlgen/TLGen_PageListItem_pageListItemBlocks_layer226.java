// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.Vector;
import org.telegram.tgnet.tl.TL_iv;

final class TLGen_PageListItem_pageListItemBlocks_layer226 extends TLGen_PageListItem_pageListItemBlocks {
    public static final int constructor = 0x25e073fc;

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        blocks = Vector.deserialize(stream, TL_iv.PageBlock::TLdeserialize, exception);
    }
}
