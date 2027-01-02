// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.Vector;

import java.util.ArrayList;

public final class TLGen_InputStorePaymentPurpose_inputStorePaymentStarsGiveaway extends TLGen_InputStorePaymentPurpose {
    public static final int constructor = 0x751f08fa;

    public int flags;
    public boolean only_new_subscribers;
    public boolean winners_are_visible;
    public long stars;
    public TLGen_InputPeer boost_peer;
    public ArrayList<TLGen_InputPeer> additional_peers = new ArrayList<>();
    public ArrayList<String> countries_iso2 = new ArrayList<>();
    public String prize_description;
    public long random_id;
    public int until_date;
    public String currency;
    public long amount;
    public int users;

    @Override
    public String getName() {
        return "inputStorePaymentStarsGiveaway";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        flags = stream.readInt32(exception);
        only_new_subscribers = hasFlag(flags, FLAG_0);
        winners_are_visible = hasFlag(flags, FLAG_3);
        stars = stream.readInt64(exception);
        boost_peer = TLGen_InputPeer.TLdeserialize(stream, stream.readInt32(exception), exception);
        if (hasFlag(flags, FLAG_1)) {
            additional_peers = Vector.deserialize(stream, TLGen_InputPeer::TLdeserialize, exception);
        }
        if (hasFlag(flags, FLAG_2)) {
            countries_iso2 = Vector.deserializeString(stream, exception);
        }
        if (hasFlag(flags, FLAG_4)) {
            prize_description = stream.readString(exception);
        }
        random_id = stream.readInt64(exception);
        until_date = stream.readInt32(exception);
        currency = stream.readString(exception);
        amount = stream.readInt64(exception);
        users = stream.readInt32(exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_0, only_new_subscribers);
        flags = setFlag(flags, FLAG_3, winners_are_visible);
        stream.writeInt32(flags);
        stream.writeInt64(stars);
        boost_peer.serializeToStream(stream);
        if (hasFlag(flags, FLAG_1)) {
            Vector.serialize(stream, additional_peers);
        }
        if (hasFlag(flags, FLAG_2)) {
            Vector.serializeString(stream, countries_iso2);
        }
        if (hasFlag(flags, FLAG_4)) {
            stream.writeString(prize_description);
        }
        stream.writeInt64(random_id);
        stream.writeInt32(until_date);
        stream.writeString(currency);
        stream.writeInt64(amount);
        stream.writeInt32(users);
    }
}
