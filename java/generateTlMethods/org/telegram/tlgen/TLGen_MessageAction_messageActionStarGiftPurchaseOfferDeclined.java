// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.tl.TL_stars;

public final class TLGen_MessageAction_messageActionStarGiftPurchaseOfferDeclined extends TLGen_MessageAction {
    public static final int constructor = 0x73ada76b;

    public boolean expired;
    public TL_stars.StarGift gift;
    public TL_stars.StarsAmount price;

    @Override
    public String getName() {
        return "messageActionStarGiftPurchaseOfferDeclined";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        flags = stream.readInt32(exception);
        expired = hasFlag(flags, FLAG_0);
        gift = TL_stars.StarGift.TLdeserialize(stream, stream.readInt32(exception), exception);
        price = TL_stars.StarsAmount.TLdeserialize(stream, stream.readInt32(exception), exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_0, expired);
        stream.writeInt32(flags);
        gift.serializeToStream(stream);
        price.serializeToStream(stream);
    }
}
