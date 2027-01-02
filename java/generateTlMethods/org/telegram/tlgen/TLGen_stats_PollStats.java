// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

public final class TLGen_stats_PollStats extends TLObject {
    public static final int constructor = 0x2999beed;

    public TLGen_StatsGraph votes_graph;

    public static TLGen_stats_PollStats TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        final TLGen_stats_PollStats result = TLGen_stats_PollStats.constructor != constructor ? null : new TLGen_stats_PollStats();
        return TLdeserialize("stats.pollStats", result, stream, constructor, exception);
    }

    @Override
    public String getName() {
        return "stats.pollStats";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        votes_graph = TLGen_StatsGraph.TLdeserialize(stream, stream.readInt32(exception), exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        votes_graph.serializeToStream(stream);
    }
}
