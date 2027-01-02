// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.Vector;

import java.util.ArrayList;

public final class TLGen_JSONValue_jsonArray extends TLGen_JSONValue {
    public static final int constructor = 0xf7444763;

    public ArrayList<TLGen_JSONValue> value = new ArrayList<>();

    @Override
    public String getName() {
        return "jsonArray";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        value = Vector.deserialize(stream, TLGen_JSONValue::TLdeserialize, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        Vector.serialize(stream, value);
    }
}
