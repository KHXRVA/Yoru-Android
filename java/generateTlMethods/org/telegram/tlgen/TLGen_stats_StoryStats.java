// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

public final class TLGen_stats_StoryStats extends TLObject {
    public static final int constructor = 0x50cd067c;

    public TLGen_StatsGraph views_graph;
    public TLGen_StatsGraph reactions_by_emotion_graph;

    public static TLGen_stats_StoryStats TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        final TLGen_stats_StoryStats result = TLGen_stats_StoryStats.constructor != constructor ? null : new TLGen_stats_StoryStats();
        return TLdeserialize("stats.storyStats", result, stream, constructor, exception);
    }

    @Override
    public String getName() {
        return "stats.storyStats";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        views_graph = TLGen_StatsGraph.TLdeserialize(stream, stream.readInt32(exception), exception);
        reactions_by_emotion_graph = TLGen_StatsGraph.TLdeserialize(stream, stream.readInt32(exception), exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        views_graph.serializeToStream(stream);
        reactions_by_emotion_graph.serializeToStream(stream);
    }
}
