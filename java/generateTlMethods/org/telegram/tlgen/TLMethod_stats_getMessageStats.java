// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;

public final class TLMethod_stats_getMessageStats extends TLMethod<TLGen_stats_MessageStats> {
    public static final int constructor = 0xb6e0a3f5;

    private int flags;
    public boolean dark;
    public TLGen_InputChannel channel;
    public int msg_id;

    @Override
    public String getName() {
        return "stats.getMessageStats";
    }

    @Override
    public TLGen_stats_MessageStats deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLGen_stats_MessageStats.TLdeserialize(stream, constructor, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_0, dark);
        stream.writeInt32(flags);
        channel.serializeToStream(stream);
        stream.writeInt32(msg_id);
    }
}
