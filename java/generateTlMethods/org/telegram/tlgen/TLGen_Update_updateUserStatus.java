// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

public final class TLGen_Update_updateUserStatus extends TLGen_Update {
    public static final int constructor = 0xe5bdf8de;

    public long user_id;
    public TLGen_UserStatus status;

    @Override
    public String getName() {
        return "updateUserStatus";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        user_id = stream.readInt64(exception);
        status = TLGen_UserStatus.TLdeserialize(stream, stream.readInt32(exception), exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeInt64(user_id);
        status.serializeToStream(stream);
    }
}
