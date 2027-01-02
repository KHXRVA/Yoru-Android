// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

public final class TLGen_Update_updateSentPhoneCode extends TLGen_Update {
    public static final int constructor = 0x504aa18f;

    public TLGen_auth_SentCode sent_code;

    @Override
    public String getName() {
        return "updateSentPhoneCode";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        sent_code = TLGen_auth_SentCode.TLdeserialize(stream, stream.readInt32(exception), exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        sent_code.serializeToStream(stream);
    }
}
