// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;
import org.telegram.tgnet.tl.TL_stars;

import java.util.ArrayList;

public final class TLGen_payments_StarGiftAuctionState extends TLObject {
    public static final int constructor = 0x6b39f4ec;

    public TL_stars.StarGift gift;
    public TLGen_StarGiftAuctionState state;
    public TLGen_StarGiftAuctionUserState user_state;
    public int timeout;
    public ArrayList<TLGen_User> users = new ArrayList<>();
    public ArrayList<TLGen_Chat> chats = new ArrayList<>();

    public static TLGen_payments_StarGiftAuctionState TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        final TLGen_payments_StarGiftAuctionState result = TLGen_payments_StarGiftAuctionState.constructor != constructor ? null : new TLGen_payments_StarGiftAuctionState();
        return TLdeserialize("payments.starGiftAuctionState", result, stream, constructor, exception);
    }

    @Override
    public String getName() {
        return "payments.starGiftAuctionState";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        gift = TL_stars.StarGift.TLdeserialize(stream, stream.readInt32(exception), exception);
        state = TLGen_StarGiftAuctionState.TLdeserialize(stream, stream.readInt32(exception), exception);
        user_state = TLGen_StarGiftAuctionUserState.TLdeserialize(stream, stream.readInt32(exception), exception);
        timeout = stream.readInt32(exception);
        users = Vector.deserialize(stream, TLGen_User::TLdeserialize, exception);
        chats = Vector.deserialize(stream, TLGen_Chat::TLdeserialize, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        gift.serializeToStream(stream);
        state.serializeToStream(stream);
        user_state.serializeToStream(stream);
        stream.writeInt32(timeout);
        Vector.serialize(stream, users);
        Vector.serialize(stream, chats);
    }
}
