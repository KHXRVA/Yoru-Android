// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

public final class TLGen_Update_updatePhoneCallSignalingData extends TLGen_Update {
    public static final int constructor = 0x2661bf09;

    public long phone_call_id;
    public byte[] data;

    @Override
    public String getName() {
        return "updatePhoneCallSignalingData";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        phone_call_id = stream.readInt64(exception);
        data = stream.readByteArray(exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeInt64(phone_call_id);
        stream.writeByteArray(data);
    }
}
