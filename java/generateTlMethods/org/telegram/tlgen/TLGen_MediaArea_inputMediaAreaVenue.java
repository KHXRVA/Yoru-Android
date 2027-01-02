// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

public final class TLGen_MediaArea_inputMediaAreaVenue extends TLGen_MediaArea {
    public static final int constructor = 0xb282217f;

    public long query_id;
    public String result_id;

    @Override
    public String getName() {
        return "inputMediaAreaVenue";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        coordinates = TLGen_MediaAreaCoordinates.TLdeserialize(stream, stream.readInt32(exception), exception);
        query_id = stream.readInt64(exception);
        result_id = stream.readString(exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        coordinates.serializeToStream(stream);
        stream.writeInt64(query_id);
        stream.writeString(result_id);
    }
}
