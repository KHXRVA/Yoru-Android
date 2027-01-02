// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;
import org.telegram.tgnet.tl.TL_stars;

import java.util.ArrayList;

public final class TLGen_payments_UniqueStarGift extends TLObject {
    public static final int constructor = 0x416c56e8;

    public TL_stars.StarGift gift;
    public ArrayList<TLGen_Chat> chats = new ArrayList<>();
    public ArrayList<TLGen_User> users = new ArrayList<>();

    public static TLGen_payments_UniqueStarGift TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        final TLGen_payments_UniqueStarGift result = TLGen_payments_UniqueStarGift.constructor != constructor ? null : new TLGen_payments_UniqueStarGift();
        return TLdeserialize("payments.uniqueStarGift", result, stream, constructor, exception);
    }

    @Override
    public String getName() {
        return "payments.uniqueStarGift";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        gift = TL_stars.StarGift.TLdeserialize(stream, stream.readInt32(exception), exception);
        chats = Vector.deserialize(stream, TLGen_Chat::TLdeserialize, exception);
        users = Vector.deserialize(stream, TLGen_User::TLdeserialize, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        gift.serializeToStream(stream);
        Vector.serialize(stream, chats);
        Vector.serialize(stream, users);
    }
}
