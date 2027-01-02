// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.Vector;
import org.telegram.tgnet.tl.TL_stars;

import java.util.ArrayList;

public final class TLGen_payments_StarGifts_starGifts extends TLGen_payments_StarGifts {
    public static final int constructor = 0x2ed82995;

    public int hash;
    public ArrayList<TL_stars.StarGift> gifts = new ArrayList<>();
    public ArrayList<TLGen_Chat> chats = new ArrayList<>();
    public ArrayList<TLGen_User> users = new ArrayList<>();

    @Override
    public String getName() {
        return "payments.starGifts";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        hash = stream.readInt32(exception);
        gifts = Vector.deserialize(stream, TL_stars.StarGift::TLdeserialize, exception);
        chats = Vector.deserialize(stream, TLGen_Chat::TLdeserialize, exception);
        users = Vector.deserialize(stream, TLGen_User::TLdeserialize, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeInt32(hash);
        Vector.serialize(stream, gifts);
        Vector.serialize(stream, chats);
        Vector.serialize(stream, users);
    }
}
