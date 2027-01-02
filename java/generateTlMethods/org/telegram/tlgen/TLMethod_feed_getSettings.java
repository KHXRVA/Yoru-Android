// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;

public final class TLMethod_feed_getSettings extends TLMethod<TLGen_FeedSettings> {
    public static final int constructor = 0xc840bdc7;

    @Override
    public String getName() {
        return "feed.getSettings";
    }

    @Override
    public TLGen_FeedSettings deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLGen_FeedSettings.TLdeserialize(stream, constructor, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
    }
}
