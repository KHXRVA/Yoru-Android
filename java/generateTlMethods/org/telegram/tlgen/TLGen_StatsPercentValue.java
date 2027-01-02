// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

public final class TLGen_StatsPercentValue extends TLObject {
    public static final int constructor = 0xcbce2fe0;

    public double part;
    public double total;

    public static TLGen_StatsPercentValue TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        final TLGen_StatsPercentValue result = TLGen_StatsPercentValue.constructor != constructor ? null : new TLGen_StatsPercentValue();
        return TLdeserialize("statsPercentValue", result, stream, constructor, exception);
    }

    @Override
    public String getName() {
        return "statsPercentValue";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        part = stream.readDouble(exception);
        total = stream.readDouble(exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeDouble(part);
        stream.writeDouble(total);
    }
}
