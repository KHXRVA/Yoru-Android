// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;

import java.util.ArrayList;

public final class TLGen_stats_MegagroupStats extends TLObject {
    public static final int constructor = 0xef7ff916;

    public TLGen_StatsDateRangeDays period;
    public TLGen_StatsAbsValueAndPrev members;
    public TLGen_StatsAbsValueAndPrev messages;
    public TLGen_StatsAbsValueAndPrev viewers;
    public TLGen_StatsAbsValueAndPrev posters;
    public TLGen_StatsGraph growth_graph;
    public TLGen_StatsGraph members_graph;
    public TLGen_StatsGraph new_members_by_source_graph;
    public TLGen_StatsGraph languages_graph;
    public TLGen_StatsGraph messages_graph;
    public TLGen_StatsGraph actions_graph;
    public TLGen_StatsGraph top_hours_graph;
    public TLGen_StatsGraph weekdays_graph;
    public ArrayList<TLGen_StatsGroupTopPoster> top_posters = new ArrayList<>();
    public ArrayList<TLGen_StatsGroupTopAdmin> top_admins = new ArrayList<>();
    public ArrayList<TLGen_StatsGroupTopInviter> top_inviters = new ArrayList<>();
    public ArrayList<TLGen_User> users = new ArrayList<>();

    public static TLGen_stats_MegagroupStats TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        final TLGen_stats_MegagroupStats result = TLGen_stats_MegagroupStats.constructor != constructor ? null : new TLGen_stats_MegagroupStats();
        return TLdeserialize("stats.megagroupStats", result, stream, constructor, exception);
    }

    @Override
    public String getName() {
        return "stats.megagroupStats";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        period = TLGen_StatsDateRangeDays.TLdeserialize(stream, stream.readInt32(exception), exception);
        members = TLGen_StatsAbsValueAndPrev.TLdeserialize(stream, stream.readInt32(exception), exception);
        messages = TLGen_StatsAbsValueAndPrev.TLdeserialize(stream, stream.readInt32(exception), exception);
        viewers = TLGen_StatsAbsValueAndPrev.TLdeserialize(stream, stream.readInt32(exception), exception);
        posters = TLGen_StatsAbsValueAndPrev.TLdeserialize(stream, stream.readInt32(exception), exception);
        growth_graph = TLGen_StatsGraph.TLdeserialize(stream, stream.readInt32(exception), exception);
        members_graph = TLGen_StatsGraph.TLdeserialize(stream, stream.readInt32(exception), exception);
        new_members_by_source_graph = TLGen_StatsGraph.TLdeserialize(stream, stream.readInt32(exception), exception);
        languages_graph = TLGen_StatsGraph.TLdeserialize(stream, stream.readInt32(exception), exception);
        messages_graph = TLGen_StatsGraph.TLdeserialize(stream, stream.readInt32(exception), exception);
        actions_graph = TLGen_StatsGraph.TLdeserialize(stream, stream.readInt32(exception), exception);
        top_hours_graph = TLGen_StatsGraph.TLdeserialize(stream, stream.readInt32(exception), exception);
        weekdays_graph = TLGen_StatsGraph.TLdeserialize(stream, stream.readInt32(exception), exception);
        top_posters = Vector.deserialize(stream, TLGen_StatsGroupTopPoster::TLdeserialize, exception);
        top_admins = Vector.deserialize(stream, TLGen_StatsGroupTopAdmin::TLdeserialize, exception);
        top_inviters = Vector.deserialize(stream, TLGen_StatsGroupTopInviter::TLdeserialize, exception);
        users = Vector.deserialize(stream, TLGen_User::TLdeserialize, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        period.serializeToStream(stream);
        members.serializeToStream(stream);
        messages.serializeToStream(stream);
        viewers.serializeToStream(stream);
        posters.serializeToStream(stream);
        growth_graph.serializeToStream(stream);
        members_graph.serializeToStream(stream);
        new_members_by_source_graph.serializeToStream(stream);
        languages_graph.serializeToStream(stream);
        messages_graph.serializeToStream(stream);
        actions_graph.serializeToStream(stream);
        top_hours_graph.serializeToStream(stream);
        weekdays_graph.serializeToStream(stream);
        Vector.serialize(stream, top_posters);
        Vector.serialize(stream, top_admins);
        Vector.serialize(stream, top_inviters);
        Vector.serialize(stream, users);
    }
}
