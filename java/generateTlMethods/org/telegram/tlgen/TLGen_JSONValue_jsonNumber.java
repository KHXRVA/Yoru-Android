// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

public final class TLGen_JSONValue_jsonNumber extends TLGen_JSONValue {
    public static final int constructor = 0x2be0dfa4;

    public double value;

    @Override
    public String getName() {
        return "jsonNumber";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        value = stream.readDouble(exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeDouble(value);
    }
}
