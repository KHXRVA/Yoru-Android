// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

public final class TLGen_InputStarGiftAuction_inputStarGiftAuctionSlug extends TLGen_InputStarGiftAuction {
    public static final int constructor = 0x7ab58308;

    public String slug;

    @Override
    public String getName() {
        return "inputStarGiftAuctionSlug";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        slug = stream.readString(exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeString(slug);
    }
}
