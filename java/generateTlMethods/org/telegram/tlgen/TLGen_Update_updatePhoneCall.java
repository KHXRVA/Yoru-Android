// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

public final class TLGen_Update_updatePhoneCall extends TLGen_Update {
    public static final int constructor = 0xab0f6b1e;

    public TLGen_PhoneCall phone_call;

    @Override
    public String getName() {
        return "updatePhoneCall";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        phone_call = TLGen_PhoneCall.TLdeserialize(stream, stream.readInt32(exception), exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        phone_call.serializeToStream(stream);
    }
}
