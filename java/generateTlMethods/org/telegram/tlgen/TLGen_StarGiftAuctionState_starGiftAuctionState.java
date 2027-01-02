// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.Vector;

import java.util.ArrayList;

public final class TLGen_StarGiftAuctionState_starGiftAuctionState extends TLGen_StarGiftAuctionState {
    public static final int constructor = 0x771a4e66;

    public int version;
    public int start_date;
    public int end_date;
    public long min_bid_amount;
    public ArrayList<TLGen_AuctionBidLevel> bid_levels = new ArrayList<>();
    public ArrayList<Long> top_bidders = new ArrayList<>();
    public int next_round_at;
    public int last_gift_num;
    public int gifts_left;
    public int current_round;
    public int total_rounds;
    public ArrayList<TLGen_StarGiftAuctionRound> rounds = new ArrayList<>();

    @Override
    public String getName() {
        return "starGiftAuctionState";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        version = stream.readInt32(exception);
        start_date = stream.readInt32(exception);
        end_date = stream.readInt32(exception);
        min_bid_amount = stream.readInt64(exception);
        bid_levels = Vector.deserialize(stream, TLGen_AuctionBidLevel::TLdeserialize, exception);
        top_bidders = Vector.deserializeLong(stream, exception);
        next_round_at = stream.readInt32(exception);
        last_gift_num = stream.readInt32(exception);
        gifts_left = stream.readInt32(exception);
        current_round = stream.readInt32(exception);
        total_rounds = stream.readInt32(exception);
        rounds = Vector.deserialize(stream, TLGen_StarGiftAuctionRound::TLdeserialize, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeInt32(version);
        stream.writeInt32(start_date);
        stream.writeInt32(end_date);
        stream.writeInt64(min_bid_amount);
        Vector.serialize(stream, bid_levels);
        Vector.serializeLong(stream, top_bidders);
        stream.writeInt32(next_round_at);
        stream.writeInt32(last_gift_num);
        stream.writeInt32(gifts_left);
        stream.writeInt32(current_round);
        stream.writeInt32(total_rounds);
        Vector.serialize(stream, rounds);
    }
}
