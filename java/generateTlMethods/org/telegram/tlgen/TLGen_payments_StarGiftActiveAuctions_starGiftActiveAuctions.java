// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.Vector;

import java.util.ArrayList;

public final class TLGen_payments_StarGiftActiveAuctions_starGiftActiveAuctions extends TLGen_payments_StarGiftActiveAuctions {
    public static final int constructor = 0xaef6abbc;

    public ArrayList<TLGen_StarGiftActiveAuctionState> auctions = new ArrayList<>();
    public ArrayList<TLGen_User> users = new ArrayList<>();
    public ArrayList<TLGen_Chat> chats = new ArrayList<>();

    @Override
    public String getName() {
        return "payments.starGiftActiveAuctions";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        auctions = Vector.deserialize(stream, TLGen_StarGiftActiveAuctionState::TLdeserialize, exception);
        users = Vector.deserialize(stream, TLGen_User::TLdeserialize, exception);
        chats = Vector.deserialize(stream, TLGen_Chat::TLdeserialize, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        Vector.serialize(stream, auctions);
        Vector.serialize(stream, users);
        Vector.serialize(stream, chats);
    }
}
