// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;

public final class TLMethod_users_getFullUser extends TLMethod<TLGen_users_UserFull> {
    public static final int constructor = 0xb60f5918;

    public TLGen_InputUser id;

    @Override
    public String getName() {
        return "users.getFullUser";
    }

    @Override
    public TLGen_users_UserFull deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLGen_users_UserFull.TLdeserialize(stream, constructor, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        id.serializeToStream(stream);
    }
}
