// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.tl.TL_stars;

public final class TLGen_MessageAction_messageActionStarGiftPurchaseOffer extends TLGen_MessageAction {
    public static final int constructor = 0x774278d4;

    public boolean accepted;
    public boolean declined;
    public TL_stars.StarGift gift;
    public TL_stars.StarsAmount price;
    public int expires_at;

    @Override
    public String getName() {
        return "messageActionStarGiftPurchaseOffer";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        flags = stream.readInt32(exception);
        accepted = hasFlag(flags, FLAG_0);
        declined = hasFlag(flags, FLAG_1);
        gift = TL_stars.StarGift.TLdeserialize(stream, stream.readInt32(exception), exception);
        price = TL_stars.StarsAmount.TLdeserialize(stream, stream.readInt32(exception), exception);
        expires_at = stream.readInt32(exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_0, accepted);
        flags = setFlag(flags, FLAG_1, declined);
        stream.writeInt32(flags);
        gift.serializeToStream(stream);
        price.serializeToStream(stream);
        stream.writeInt32(expires_at);
    }
}
