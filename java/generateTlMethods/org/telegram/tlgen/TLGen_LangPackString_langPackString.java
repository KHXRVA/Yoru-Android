// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

public final class TLGen_LangPackString_langPackString extends TLGen_LangPackString {
    public static final int constructor = 0xcad181f6;

    @Override
    public String getName() {
        return "langPackString";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        key = stream.readString(exception);
        value = stream.readString(exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeString(key);
        stream.writeString(value);
    }
}
