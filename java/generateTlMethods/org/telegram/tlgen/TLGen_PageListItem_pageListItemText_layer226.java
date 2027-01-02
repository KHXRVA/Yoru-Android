// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.tl.TL_iv;

final class TLGen_PageListItem_pageListItemText_layer226 extends TLGen_PageListItem_pageListItemText {
    public static final int constructor = 0xb92fb6cd;

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        text = TL_iv.RichText.TLdeserialize(stream, stream.readInt32(exception), exception);
    }
}
