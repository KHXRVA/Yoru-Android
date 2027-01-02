// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;

public final class TLMethod_feed_getFeed extends TLMethod<TLGen_feed_FeedMessages> {
    public static final int constructor = 0x9be28f71;

    private int flags;
    public boolean offset_to_max_read;
    public int filter_id;
    public TLGen_FeedSourcesSettings settings;
    public TLGen_FeedPosition offset_position;
    public int add_offset;
    public int limit;
    public TLGen_FeedPosition max_position;
    public TLGen_FeedPosition min_position;
    public long hash;

    @Override
    public String getName() {
        return "feed.getFeed";
    }

    @Override
    public TLGen_feed_FeedMessages deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLGen_feed_FeedMessages.TLdeserialize(stream, constructor, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_3, offset_to_max_read);
        flags = setFlag(flags, FLAG_4, settings != null);
        flags = setFlag(flags, FLAG_0, offset_position != null);
        flags = setFlag(flags, FLAG_1, max_position != null);
        flags = setFlag(flags, FLAG_2, min_position != null);
        stream.writeInt32(flags);
        stream.writeInt32(filter_id);
        if (hasFlag(flags, FLAG_4)) {
            settings.serializeToStream(stream);
        }
        if (hasFlag(flags, FLAG_0)) {
            offset_position.serializeToStream(stream);
        }
        stream.writeInt32(add_offset);
        stream.writeInt32(limit);
        if (hasFlag(flags, FLAG_1)) {
            max_position.serializeToStream(stream);
        }
        if (hasFlag(flags, FLAG_2)) {
            min_position.serializeToStream(stream);
        }
        stream.writeInt64(hash);
    }
}
