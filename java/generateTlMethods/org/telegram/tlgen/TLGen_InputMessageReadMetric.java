// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

public final class TLGen_InputMessageReadMetric extends TLObject {
    public static final int constructor = 0xea8fc40d;

    public int msg_id;
    public long view_id;
    public int time_in_view_ms;
    public int active_time_in_view_ms;
    public int height_to_viewport_ratio_permille;
    public int seen_range_ratio_permille;
    public int flags;
    public long recommendation_id;
    public int recommendation_rank;
    public String recommendation_role;
    public String surface;
    public int event_time;

    public static TLGen_InputMessageReadMetric TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        final TLGen_InputMessageReadMetric result = TLGen_InputMessageReadMetric.constructor != constructor ? null : new TLGen_InputMessageReadMetric();
        return TLdeserialize("inputMessageReadMetric", result, stream, constructor, exception);
    }

    @Override
    public String getName() {
        return "inputMessageReadMetric";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        msg_id = stream.readInt32(exception);
        view_id = stream.readInt64(exception);
        time_in_view_ms = stream.readInt32(exception);
        active_time_in_view_ms = stream.readInt32(exception);
        height_to_viewport_ratio_permille = stream.readInt32(exception);
        seen_range_ratio_permille = stream.readInt32(exception);
        flags = stream.readInt32(exception);
        if (hasFlag(flags, FLAG_0)) {
            recommendation_id = stream.readInt64(exception);
        }
        if (hasFlag(flags, FLAG_1)) {
            recommendation_rank = stream.readInt32(exception);
        }
        if (hasFlag(flags, FLAG_2)) {
            recommendation_role = stream.readString(exception);
        }
        if (hasFlag(flags, FLAG_3)) {
            surface = stream.readString(exception);
        }
        if (hasFlag(flags, FLAG_4)) {
            event_time = stream.readInt32(exception);
        }
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeInt32(msg_id);
        stream.writeInt64(view_id);
        stream.writeInt32(time_in_view_ms);
        stream.writeInt32(active_time_in_view_ms);
        stream.writeInt32(height_to_viewport_ratio_permille);
        stream.writeInt32(seen_range_ratio_permille);
        stream.writeInt32(flags);
        if (hasFlag(flags, FLAG_0)) {
            stream.writeInt64(recommendation_id);
        }
        if (hasFlag(flags, FLAG_1)) {
            stream.writeInt32(recommendation_rank);
        }
        if (hasFlag(flags, FLAG_2)) {
            stream.writeString(recommendation_role);
        }
        if (hasFlag(flags, FLAG_3)) {
            stream.writeString(surface);
        }
        if (hasFlag(flags, FLAG_4)) {
            stream.writeInt32(event_time);
        }
    }
}
