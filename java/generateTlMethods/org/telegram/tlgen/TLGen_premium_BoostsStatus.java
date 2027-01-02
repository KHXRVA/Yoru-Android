// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;

import java.util.ArrayList;

public final class TLGen_premium_BoostsStatus extends TLObject {
    public static final int constructor = 0x4959427a;

    private int flags;
    public boolean my_boost;
    public int level;
    public int current_level_boosts;
    public int boosts;
    public int gift_boosts;
    public int next_level_boosts;
    public TLGen_StatsPercentValue premium_audience;
    public String boost_url;
    public ArrayList<TLGen_PrepaidGiveaway> prepaid_giveaways = new ArrayList<>();
    public ArrayList<Integer> my_boost_slots;

    public static TLGen_premium_BoostsStatus TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        final TLGen_premium_BoostsStatus result = TLGen_premium_BoostsStatus.constructor != constructor ? null : new TLGen_premium_BoostsStatus();
        return TLdeserialize("premium.boostsStatus", result, stream, constructor, exception);
    }

    @Override
    public String getName() {
        return "premium.boostsStatus";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        flags = stream.readInt32(exception);
        my_boost = hasFlag(flags, FLAG_2);
        level = stream.readInt32(exception);
        current_level_boosts = stream.readInt32(exception);
        boosts = stream.readInt32(exception);
        if (hasFlag(flags, FLAG_4)) {
            gift_boosts = stream.readInt32(exception);
        }
        if (hasFlag(flags, FLAG_0)) {
            next_level_boosts = stream.readInt32(exception);
        }
        if (hasFlag(flags, FLAG_1)) {
            premium_audience = TLGen_StatsPercentValue.TLdeserialize(stream, stream.readInt32(exception), exception);
        }
        boost_url = stream.readString(exception);
        if (hasFlag(flags, FLAG_3)) {
            prepaid_giveaways = Vector.deserialize(stream, TLGen_PrepaidGiveaway::TLdeserialize, exception);
        }
        if (hasFlag(flags, FLAG_2)) {
            my_boost_slots = Vector.deserializeInt(stream, exception);
        }
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_1, premium_audience != null);
        stream.writeInt32(flags);
        stream.writeInt32(level);
        stream.writeInt32(current_level_boosts);
        stream.writeInt32(boosts);
        if (hasFlag(flags, FLAG_4)) {
            stream.writeInt32(gift_boosts);
        }
        if (hasFlag(flags, FLAG_0)) {
            stream.writeInt32(next_level_boosts);
        }
        if (hasFlag(flags, FLAG_1)) {
            premium_audience.serializeToStream(stream);
        }
        stream.writeString(boost_url);
        if (hasFlag(flags, FLAG_3)) {
            Vector.serialize(stream, prepaid_giveaways);
        }
        if (hasFlag(flags, FLAG_2)) {
            Vector.serializeInt(stream, my_boost_slots);
        }
    }
}
