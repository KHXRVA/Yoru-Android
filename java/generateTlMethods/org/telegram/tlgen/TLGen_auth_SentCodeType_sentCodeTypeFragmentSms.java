// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

public final class TLGen_auth_SentCodeType_sentCodeTypeFragmentSms extends TLGen_auth_SentCodeType {
    public static final int constructor = 0xd9565c39;

    @Override
    public String getName() {
        return "auth.sentCodeTypeFragmentSms";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        url = stream.readString(exception);
        length = stream.readInt32(exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeString(url);
        stream.writeInt32(length);
    }
}
