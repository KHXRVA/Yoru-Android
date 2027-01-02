// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

public final class TLGen_StatsGraph_statsGraph extends TLGen_StatsGraph {
    public static final int constructor = 0x8ea464b6;

    private int flags;
    public TLGen_DataJSON json;
    public String zoom_token;

    @Override
    public String getName() {
        return "statsGraph";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        flags = stream.readInt32(exception);
        json = TLGen_DataJSON.TLdeserialize(stream, stream.readInt32(exception), exception);
        if (hasFlag(flags, FLAG_0)) {
            zoom_token = stream.readString(exception);
        }
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeInt32(flags);
        json.serializeToStream(stream);
        if (hasFlag(flags, FLAG_0)) {
            stream.writeString(zoom_token);
        }
    }
}
