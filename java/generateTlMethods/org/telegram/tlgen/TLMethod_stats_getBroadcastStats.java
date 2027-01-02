// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;

public final class TLMethod_stats_getBroadcastStats extends TLMethod<TLGen_stats_BroadcastStats> {
    public static final int constructor = 0xab42441a;

    private int flags;
    public boolean dark;
    public TLGen_InputChannel channel;

    @Override
    public String getName() {
        return "stats.getBroadcastStats";
    }

    @Override
    public TLGen_stats_BroadcastStats deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLGen_stats_BroadcastStats.TLdeserialize(stream, constructor, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_0, dark);
        stream.writeInt32(flags);
        channel.serializeToStream(stream);
    }
}
