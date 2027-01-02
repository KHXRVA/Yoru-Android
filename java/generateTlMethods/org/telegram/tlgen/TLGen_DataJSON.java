// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

public final class TLGen_DataJSON extends TLObject {
    public static final int constructor = 0x7d748d04;

    public String data;

    public static TLGen_DataJSON TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        final TLGen_DataJSON result = TLGen_DataJSON.constructor != constructor ? null : new TLGen_DataJSON();
        return TLdeserialize("dataJSON", result, stream, constructor, exception);
    }

    @Override
    public String getName() {
        return "dataJSON";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        data = stream.readString(exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeString(data);
    }
}
