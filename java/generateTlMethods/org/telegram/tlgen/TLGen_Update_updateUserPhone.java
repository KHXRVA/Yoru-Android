// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

public final class TLGen_Update_updateUserPhone extends TLGen_Update {
    public static final int constructor = 0x5492a13;

    public long user_id;
    public String phone;

    @Override
    public String getName() {
        return "updateUserPhone";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        user_id = stream.readInt64(exception);
        phone = stream.readString(exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeInt64(user_id);
        stream.writeString(phone);
    }
}
