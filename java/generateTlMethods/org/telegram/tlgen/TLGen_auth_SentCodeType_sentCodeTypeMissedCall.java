// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

public final class TLGen_auth_SentCodeType_sentCodeTypeMissedCall extends TLGen_auth_SentCodeType {
    public static final int constructor = 0x82006484;

    @Override
    public String getName() {
        return "auth.sentCodeTypeMissedCall";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        prefix = stream.readString(exception);
        length = stream.readInt32(exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeString(prefix);
        stream.writeInt32(length);
    }
}
