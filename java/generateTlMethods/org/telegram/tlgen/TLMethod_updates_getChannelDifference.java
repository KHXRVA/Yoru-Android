// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;

public final class TLMethod_updates_getChannelDifference extends TLMethod<TLGen_updates_ChannelDifference> {
    public static final int constructor = 0x3173d78;

    private int flags;
    public boolean force;
    public TLGen_InputChannel channel;
    public TLGen_ChannelMessagesFilter filter;
    public int pts;
    public int limit;

    @Override
    public String getName() {
        return "updates.getChannelDifference";
    }

    @Override
    public TLGen_updates_ChannelDifference deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLGen_updates_ChannelDifference.TLdeserialize(stream, constructor, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_0, force);
        stream.writeInt32(flags);
        channel.serializeToStream(stream);
        filter.serializeToStream(stream);
        stream.writeInt32(pts);
        stream.writeInt32(limit);
    }
}
