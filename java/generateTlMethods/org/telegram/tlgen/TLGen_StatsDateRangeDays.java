// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

public final class TLGen_StatsDateRangeDays extends TLObject {
    public static final int constructor = 0xb637edaf;

    public int min_date;
    public int max_date;

    public static TLGen_StatsDateRangeDays TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        final TLGen_StatsDateRangeDays result = TLGen_StatsDateRangeDays.constructor != constructor ? null : new TLGen_StatsDateRangeDays();
        return TLdeserialize("statsDateRangeDays", result, stream, constructor, exception);
    }

    @Override
    public String getName() {
        return "statsDateRangeDays";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        min_date = stream.readInt32(exception);
        max_date = stream.readInt32(exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeInt32(min_date);
        stream.writeInt32(max_date);
    }
}
