// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

public final class TLGen_auth_LoggedOut extends TLObject {
    public static final int constructor = 0xc3a2835f;

    private int flags;
    public byte[] future_auth_token;

    public static TLGen_auth_LoggedOut TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        final TLGen_auth_LoggedOut result = TLGen_auth_LoggedOut.constructor != constructor ? null : new TLGen_auth_LoggedOut();
        return TLdeserialize("auth.loggedOut", result, stream, constructor, exception);
    }

    @Override
    public String getName() {
        return "auth.loggedOut";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        flags = stream.readInt32(exception);
        if (hasFlag(flags, FLAG_0)) {
            future_auth_token = stream.readByteArray(exception);
        }
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeInt32(flags);
        if (hasFlag(flags, FLAG_0)) {
            stream.writeByteArray(future_auth_token);
        }
    }
}
