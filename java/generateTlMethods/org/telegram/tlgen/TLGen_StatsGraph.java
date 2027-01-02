// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

public abstract class TLGen_StatsGraph extends TLObject {
    public float rate;

    public static TLGen_StatsGraph TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        return TLdeserialize("StatsGraph", fromConstructor(constructor), stream, constructor, exception);
    }

    private static TLGen_StatsGraph fromConstructor(int constructor) {
        switch (constructor) {
            case TLGen_StatsGraph_statsGraph.constructor:
                return new TLGen_StatsGraph_statsGraph();
            case TLGen_StatsGraph_statsGraphAsync.constructor:
                return new TLGen_StatsGraph_statsGraphAsync();
            case TLGen_StatsGraph_statsGraphError.constructor:
                return new TLGen_StatsGraph_statsGraphError();
        }
        return null;
    }
}
