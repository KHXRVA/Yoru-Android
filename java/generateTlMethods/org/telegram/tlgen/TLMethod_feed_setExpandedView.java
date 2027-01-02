// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;

public final class TLMethod_feed_setExpandedView extends TLMethod<TLGen_FeedSettings> {
    public static final int constructor = 0xd09bf9b7;

    public boolean expanded_view;

    @Override
    public String getName() {
        return "feed.setExpandedView";
    }

    @Override
    public TLGen_FeedSettings deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLGen_FeedSettings.TLdeserialize(stream, constructor, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeBool(expanded_view);
    }
}
