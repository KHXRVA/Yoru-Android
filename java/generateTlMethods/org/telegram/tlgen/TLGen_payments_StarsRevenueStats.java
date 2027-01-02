// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

public final class TLGen_payments_StarsRevenueStats extends TLObject {
    public static final int constructor = 0x6c207376;

    private int flags;
    public TLGen_StatsGraph top_hours_graph;
    public TLGen_StatsGraph revenue_graph;
    public TLGen_StarsRevenueStatus status;
    public double usd_rate;

    public static TLGen_payments_StarsRevenueStats TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        final TLGen_payments_StarsRevenueStats result = TLGen_payments_StarsRevenueStats.constructor != constructor ? null : new TLGen_payments_StarsRevenueStats();
        return TLdeserialize("payments.starsRevenueStats", result, stream, constructor, exception);
    }

    @Override
    public String getName() {
        return "payments.starsRevenueStats";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        flags = stream.readInt32(exception);
        if (hasFlag(flags, FLAG_0)) {
            top_hours_graph = TLGen_StatsGraph.TLdeserialize(stream, stream.readInt32(exception), exception);
        }
        revenue_graph = TLGen_StatsGraph.TLdeserialize(stream, stream.readInt32(exception), exception);
        status = TLGen_StarsRevenueStatus.TLdeserialize(stream, stream.readInt32(exception), exception);
        usd_rate = stream.readDouble(exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_0, top_hours_graph != null);
        stream.writeInt32(flags);
        if (hasFlag(flags, FLAG_0)) {
            top_hours_graph.serializeToStream(stream);
        }
        revenue_graph.serializeToStream(stream);
        status.serializeToStream(stream);
        stream.writeDouble(usd_rate);
    }
}
