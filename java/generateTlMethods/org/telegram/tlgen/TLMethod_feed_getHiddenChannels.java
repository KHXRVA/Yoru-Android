// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;

public final class TLMethod_feed_getHiddenChannels extends TLMethod<TLGen_feed_HiddenChannels> {
    public static final int constructor = 0xed7bf82b;

    private int flags;
    public String query;
    public String offset;
    public int limit;

    @Override
    public String getName() {
        return "feed.getHiddenChannels";
    }

    @Override
    public TLGen_feed_HiddenChannels deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLGen_feed_HiddenChannels.TLdeserialize(stream, constructor, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_0, query != null);
        stream.writeInt32(flags);
        if (hasFlag(flags, FLAG_0)) {
            stream.writeString(query);
        }
        stream.writeString(offset);
        stream.writeInt32(limit);
    }
}
