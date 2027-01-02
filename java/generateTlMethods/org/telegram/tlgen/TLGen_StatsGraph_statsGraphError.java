// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

public final class TLGen_StatsGraph_statsGraphError extends TLGen_StatsGraph {
    public static final int constructor = 0xbedc9822;

    public String error;

    @Override
    public String getName() {
        return "statsGraphError";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        error = stream.readString(exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeString(error);
    }
}
