// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

public final class TLGen_StatsGraph_statsGraphAsync extends TLGen_StatsGraph {
    public static final int constructor = 0x4a27eb2d;

    public String token;

    @Override
    public String getName() {
        return "statsGraphAsync";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        token = stream.readString(exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeString(token);
    }
}
