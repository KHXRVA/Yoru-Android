// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;

import java.util.ArrayList;

public final class TLGen_payments_StarGiftAuctionAcquiredGifts extends TLObject {
    public static final int constructor = 0x7d5bd1f0;

    public ArrayList<TLGen_StarGiftAuctionAcquiredGift> gifts = new ArrayList<>();
    public ArrayList<TLGen_User> users = new ArrayList<>();
    public ArrayList<TLGen_Chat> chats = new ArrayList<>();

    public static TLGen_payments_StarGiftAuctionAcquiredGifts TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        final TLGen_payments_StarGiftAuctionAcquiredGifts result = TLGen_payments_StarGiftAuctionAcquiredGifts.constructor != constructor ? null : new TLGen_payments_StarGiftAuctionAcquiredGifts();
        return TLdeserialize("payments.starGiftAuctionAcquiredGifts", result, stream, constructor, exception);
    }

    @Override
    public String getName() {
        return "payments.starGiftAuctionAcquiredGifts";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        gifts = Vector.deserialize(stream, TLGen_StarGiftAuctionAcquiredGift::TLdeserialize, exception);
        users = Vector.deserialize(stream, TLGen_User::TLdeserialize, exception);
        chats = Vector.deserialize(stream, TLGen_Chat::TLdeserialize, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        Vector.serialize(stream, gifts);
        Vector.serialize(stream, users);
        Vector.serialize(stream, chats);
    }
}
