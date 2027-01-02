// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;

public final class TLMethod_stats_loadAsyncGraph extends TLMethod<TLGen_StatsGraph> {
    public static final int constructor = 0x621d5fa0;

    public int flags;
    public String token;
    public long x;

    @Override
    public String getName() {
        return "stats.loadAsyncGraph";
    }

    @Override
    public TLGen_StatsGraph deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLGen_StatsGraph.TLdeserialize(stream, constructor, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeInt32(flags);
        stream.writeString(token);
        if (hasFlag(flags, FLAG_0)) {
            stream.writeInt64(x);
        }
    }
}
