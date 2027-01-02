// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

public final class TLGen_StatsAbsValueAndPrev extends TLObject {
    public static final int constructor = 0xcb43acde;

    public double current;
    public double previous;

    public static TLGen_StatsAbsValueAndPrev TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        final TLGen_StatsAbsValueAndPrev result = TLGen_StatsAbsValueAndPrev.constructor != constructor ? null : new TLGen_StatsAbsValueAndPrev();
        return TLdeserialize("statsAbsValueAndPrev", result, stream, constructor, exception);
    }

    @Override
    public String getName() {
        return "statsAbsValueAndPrev";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        current = stream.readDouble(exception);
        previous = stream.readDouble(exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeDouble(current);
        stream.writeDouble(previous);
    }
}
