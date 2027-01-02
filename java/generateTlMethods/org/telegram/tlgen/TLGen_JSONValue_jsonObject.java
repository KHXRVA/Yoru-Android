// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.Vector;

import java.util.ArrayList;

public final class TLGen_JSONValue_jsonObject extends TLGen_JSONValue {
    public static final int constructor = 0x99c1d49d;

    public ArrayList<TLGen_JSONObjectValue> value = new ArrayList<>();

    @Override
    public String getName() {
        return "jsonObject";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        value = Vector.deserialize(stream, TLGen_JSONObjectValue::TLdeserialize, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        Vector.serialize(stream, value);
    }
}
