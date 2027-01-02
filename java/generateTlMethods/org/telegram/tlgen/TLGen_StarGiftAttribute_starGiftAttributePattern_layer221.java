// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.messenger.utils.tlutils.TLStarGiftAttributeHelper;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLRPC;

final class TLGen_StarGiftAttribute_starGiftAttributePattern_layer221 extends TLGen_StarGiftAttribute_starGiftAttributePattern {
    public static final int constructor = 0x13acff19;

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        name = stream.readString(exception);
        document = TLRPC.Document.TLdeserialize(stream, stream.readInt32(exception), exception);
        rarity = TLStarGiftAttributeHelper.ofPermille(stream.readInt32(exception));
    }
}
