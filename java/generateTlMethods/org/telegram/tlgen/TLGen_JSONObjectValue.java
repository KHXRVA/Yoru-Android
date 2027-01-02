// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

public final class TLGen_JSONObjectValue extends TLObject {
    public static final int constructor = 0xc0de1bd9;

    public String key;
    public TLGen_JSONValue value;

    public static TLGen_JSONObjectValue TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        final TLGen_JSONObjectValue result = TLGen_JSONObjectValue.constructor != constructor ? null : new TLGen_JSONObjectValue();
        return TLdeserialize("jsonObjectValue", result, stream, constructor, exception);
    }

    @Override
    public String getName() {
        return "jsonObjectValue";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        key = stream.readString(exception);
        value = TLGen_JSONValue.TLdeserialize(stream, stream.readInt32(exception), exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeString(key);
        value.serializeToStream(stream);
    }
}
