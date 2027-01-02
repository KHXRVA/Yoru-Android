// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

public final class TLGen_SearchPostsFlood extends TLObject {
    public static final int constructor = 0x3e0b5b6a;

    public int flags;
    public boolean query_is_free;
    public int total_daily;
    public int remains;
    public int wait_till;
    public long stars_amount;

    public static TLGen_SearchPostsFlood TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        final TLGen_SearchPostsFlood result = TLGen_SearchPostsFlood.constructor != constructor ? null : new TLGen_SearchPostsFlood();
        return TLdeserialize("searchPostsFlood", result, stream, constructor, exception);
    }

    @Override
    public String getName() {
        return "searchPostsFlood";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        flags = stream.readInt32(exception);
        query_is_free = hasFlag(flags, FLAG_0);
        total_daily = stream.readInt32(exception);
        remains = stream.readInt32(exception);
        if (hasFlag(flags, FLAG_1)) {
            wait_till = stream.readInt32(exception);
        }
        stars_amount = stream.readInt64(exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_0, query_is_free);
        stream.writeInt32(flags);
        stream.writeInt32(total_daily);
        stream.writeInt32(remains);
        if (hasFlag(flags, FLAG_1)) {
            stream.writeInt32(wait_till);
        }
        stream.writeInt64(stars_amount);
    }
}
