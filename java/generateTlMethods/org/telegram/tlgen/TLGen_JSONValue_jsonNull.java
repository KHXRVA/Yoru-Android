// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.OutputSerializedData;

public final class TLGen_JSONValue_jsonNull extends TLGen_JSONValue {
    public static final int constructor = 0x3f6d7b68;

    @Override
    public String getName() {
        return "jsonNull";
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
    }
}
