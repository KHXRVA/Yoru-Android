// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

public final class TLGen_JSONValue_jsonBool extends TLGen_JSONValue {
    public static final int constructor = 0xc7345e6a;

    public boolean value;

    @Override
    public String getName() {
        return "jsonBool";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        value = stream.readBool(exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeBool(value);
    }
}
