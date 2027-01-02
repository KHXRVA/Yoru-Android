// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;

public final class TLMethod_feed_getForYou extends TLMethod<TLGen_feed_ForYouFeed> {
    public static final int constructor = 0x33b8e5eb;

    private int flags;
    public boolean refresh;
    public String query;
    public int limit;

    @Override
    public String getName() {
        return "feed.getForYou";
    }

    @Override
    public TLGen_feed_ForYouFeed deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLGen_feed_ForYouFeed.TLdeserialize(stream, constructor, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_1, refresh);
        flags = setFlag(flags, FLAG_0, query != null);
        stream.writeInt32(flags);
        if (hasFlag(flags, FLAG_0)) {
            stream.writeString(query);
        }
        stream.writeInt32(limit);
    }
}
