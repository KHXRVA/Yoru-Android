// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;

import java.util.ArrayList;

public final class TLGen_stats_BroadcastStats extends TLObject {
    public static final int constructor = 0x396ca5fc;

    public TLGen_StatsDateRangeDays period;
    public TLGen_StatsAbsValueAndPrev followers;
    public TLGen_StatsAbsValueAndPrev views_per_post;
    public TLGen_StatsAbsValueAndPrev shares_per_post;
    public TLGen_StatsAbsValueAndPrev reactions_per_post;
    public TLGen_StatsAbsValueAndPrev views_per_story;
    public TLGen_StatsAbsValueAndPrev shares_per_story;
    public TLGen_StatsAbsValueAndPrev reactions_per_story;
    public TLGen_StatsPercentValue enabled_notifications;
    public TLGen_StatsGraph growth_graph;
    public TLGen_StatsGraph followers_graph;
    public TLGen_StatsGraph mute_graph;
    public TLGen_StatsGraph top_hours_graph;
    public TLGen_StatsGraph interactions_graph;
    public TLGen_StatsGraph iv_interactions_graph;
    public TLGen_StatsGraph views_by_source_graph;
    public TLGen_StatsGraph new_followers_by_source_graph;
    public TLGen_StatsGraph languages_graph;
    public TLGen_StatsGraph reactions_by_emotion_graph;
    public TLGen_StatsGraph story_interactions_graph;
    public TLGen_StatsGraph story_reactions_by_emotion_graph;
    public ArrayList<TLGen_PostInteractionCounters> recent_posts_interactions = new ArrayList<>();

    public static TLGen_stats_BroadcastStats TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        final TLGen_stats_BroadcastStats result = TLGen_stats_BroadcastStats.constructor != constructor ? null : new TLGen_stats_BroadcastStats();
        return TLdeserialize("stats.broadcastStats", result, stream, constructor, exception);
    }

    @Override
    public String getName() {
        return "stats.broadcastStats";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        period = TLGen_StatsDateRangeDays.TLdeserialize(stream, stream.readInt32(exception), exception);
        followers = TLGen_StatsAbsValueAndPrev.TLdeserialize(stream, stream.readInt32(exception), exception);
        views_per_post = TLGen_StatsAbsValueAndPrev.TLdeserialize(stream, stream.readInt32(exception), exception);
        shares_per_post = TLGen_StatsAbsValueAndPrev.TLdeserialize(stream, stream.readInt32(exception), exception);
        reactions_per_post = TLGen_StatsAbsValueAndPrev.TLdeserialize(stream, stream.readInt32(exception), exception);
        views_per_story = TLGen_StatsAbsValueAndPrev.TLdeserialize(stream, stream.readInt32(exception), exception);
        shares_per_story = TLGen_StatsAbsValueAndPrev.TLdeserialize(stream, stream.readInt32(exception), exception);
        reactions_per_story = TLGen_StatsAbsValueAndPrev.TLdeserialize(stream, stream.readInt32(exception), exception);
        enabled_notifications = TLGen_StatsPercentValue.TLdeserialize(stream, stream.readInt32(exception), exception);
        growth_graph = TLGen_StatsGraph.TLdeserialize(stream, stream.readInt32(exception), exception);
        followers_graph = TLGen_StatsGraph.TLdeserialize(stream, stream.readInt32(exception), exception);
        mute_graph = TLGen_StatsGraph.TLdeserialize(stream, stream.readInt32(exception), exception);
        top_hours_graph = TLGen_StatsGraph.TLdeserialize(stream, stream.readInt32(exception), exception);
        interactions_graph = TLGen_StatsGraph.TLdeserialize(stream, stream.readInt32(exception), exception);
        iv_interactions_graph = TLGen_StatsGraph.TLdeserialize(stream, stream.readInt32(exception), exception);
        views_by_source_graph = TLGen_StatsGraph.TLdeserialize(stream, stream.readInt32(exception), exception);
        new_followers_by_source_graph = TLGen_StatsGraph.TLdeserialize(stream, stream.readInt32(exception), exception);
        languages_graph = TLGen_StatsGraph.TLdeserialize(stream, stream.readInt32(exception), exception);
        reactions_by_emotion_graph = TLGen_StatsGraph.TLdeserialize(stream, stream.readInt32(exception), exception);
        story_interactions_graph = TLGen_StatsGraph.TLdeserialize(stream, stream.readInt32(exception), exception);
        story_reactions_by_emotion_graph = TLGen_StatsGraph.TLdeserialize(stream, stream.readInt32(exception), exception);
        recent_posts_interactions = Vector.deserialize(stream, TLGen_PostInteractionCounters::TLdeserialize, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        period.serializeToStream(stream);
        followers.serializeToStream(stream);
        views_per_post.serializeToStream(stream);
        shares_per_post.serializeToStream(stream);
        reactions_per_post.serializeToStream(stream);
        views_per_story.serializeToStream(stream);
        shares_per_story.serializeToStream(stream);
        reactions_per_story.serializeToStream(stream);
        enabled_notifications.serializeToStream(stream);
        growth_graph.serializeToStream(stream);
        followers_graph.serializeToStream(stream);
        mute_graph.serializeToStream(stream);
        top_hours_graph.serializeToStream(stream);
        interactions_graph.serializeToStream(stream);
        iv_interactions_graph.serializeToStream(stream);
        views_by_source_graph.serializeToStream(stream);
        new_followers_by_source_graph.serializeToStream(stream);
        languages_graph.serializeToStream(stream);
        reactions_by_emotion_graph.serializeToStream(stream);
        story_interactions_graph.serializeToStream(stream);
        story_reactions_by_emotion_graph.serializeToStream(stream);
        Vector.serialize(stream, recent_posts_interactions);
    }
}
