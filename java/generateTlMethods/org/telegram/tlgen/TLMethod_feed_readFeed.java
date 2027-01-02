// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;

public final class TLMethod_feed_readFeed extends TLMethod<TLGen_Updates> {
    public static final int constructor = 0xb436c1ff;

    public int filter_id;
    public TLGen_FeedPosition max_position;

    @Override
    public String getName() {
        return "feed.readFeed";
    }

    @Override
    public TLGen_Updates deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLGen_Updates.TLdeserialize(stream, constructor, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeInt32(filter_id);
        max_position.serializeToStream(stream);
    }
}
