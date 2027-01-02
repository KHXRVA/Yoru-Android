// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.Vector;

public final class TLGen_users_Users_users extends TLGen_users_Users {
    public static final int constructor = 0x62d706b8;

    @Override
    public String getName() {
        return "users.users";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        users = Vector.deserialize(stream, TLGen_User::TLdeserialize, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        Vector.serialize(stream, users);
    }
}
