// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

public final class TLGen_feed_FeedMessages_feedMessagesNotModified extends TLGen_feed_FeedMessages {
    public static final int constructor = 0xc7a196e2;

    public TLGen_FeedSettings settings;

    @Override
    public String getName() {
        return "feed.feedMessagesNotModified";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        settings = TLGen_FeedSettings.TLdeserialize(stream, stream.readInt32(exception), exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        settings.serializeToStream(stream);
    }
}
