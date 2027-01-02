// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

public final class TLGen_LangPackString_langPackStringDeleted extends TLGen_LangPackString {
    public static final int constructor = 0x2979eeb2;

    @Override
    public String getName() {
        return "langPackStringDeleted";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        key = stream.readString(exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeString(key);
    }
}
