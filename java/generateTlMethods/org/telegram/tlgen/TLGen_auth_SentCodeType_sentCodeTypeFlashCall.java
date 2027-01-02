// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

public final class TLGen_auth_SentCodeType_sentCodeTypeFlashCall extends TLGen_auth_SentCodeType {
    public static final int constructor = 0xab03c6d9;

    @Override
    public String getName() {
        return "auth.sentCodeTypeFlashCall";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        pattern = stream.readString(exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeString(pattern);
    }
}
