// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

public final class TLGen_PrepaidGiveaway_prepaidStarsGiveaway extends TLGen_PrepaidGiveaway {
    public static final int constructor = 0x9a9d77e0;

    public long stars;
    public int boosts;
    public int date;

    @Override
    public String getName() {
        return "prepaidStarsGiveaway";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        id = stream.readInt64(exception);
        stars = stream.readInt64(exception);
        quantity = stream.readInt32(exception);
        boosts = stream.readInt32(exception);
        date = stream.readInt32(exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeInt64(id);
        stream.writeInt64(stars);
        stream.writeInt32(quantity);
        stream.writeInt32(boosts);
        stream.writeInt32(date);
    }
}
