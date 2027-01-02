// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

public final class TLGen_StarsRating extends TLObject {
    public static final int constructor = 0x1b0e4f07;

    private int flags;
    public int level;
    public long current_level_stars;
    public long stars;
    public long next_level_stars;

    public static TLGen_StarsRating TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        final TLGen_StarsRating result = TLGen_StarsRating.constructor != constructor ? null : new TLGen_StarsRating();
        return TLdeserialize("starsRating", result, stream, constructor, exception);
    }

    @Override
    public String getName() {
        return "starsRating";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        flags = stream.readInt32(exception);
        level = stream.readInt32(exception);
        current_level_stars = stream.readInt64(exception);
        stars = stream.readInt64(exception);
        if (hasFlag(flags, FLAG_0)) {
            next_level_stars = stream.readInt64(exception);
        }
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeInt32(flags);
        stream.writeInt32(level);
        stream.writeInt64(current_level_stars);
        stream.writeInt64(stars);
        if (hasFlag(flags, FLAG_0)) {
            stream.writeInt64(next_level_stars);
        }
    }
}
