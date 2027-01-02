// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.messenger.utils.tlutils.TLStarGiftAttributeHelper;
import org.telegram.tgnet.InputSerializedData;

final class TLGen_StarGiftAttribute_starGiftAttributeBackdrop_layer221 extends TLGen_StarGiftAttribute_starGiftAttributeBackdrop {
    public static final int constructor = 0xd93d859c;

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        name = stream.readString(exception);
        backdrop_id = stream.readInt32(exception);
        center_color = stream.readInt32(exception);
        edge_color = stream.readInt32(exception);
        pattern_color = stream.readInt32(exception);
        text_color = stream.readInt32(exception);
        rarity = TLStarGiftAttributeHelper.ofPermille(stream.readInt32(exception));
    }
}
