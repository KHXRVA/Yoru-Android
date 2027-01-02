// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;

public final class TLMethod_auth_logOut extends TLMethod<TLGen_auth_LoggedOut> {
    public static final int constructor = 0x3e72ba19;

    @Override
    public String getName() {
        return "auth.logOut";
    }

    @Override
    public TLGen_auth_LoggedOut deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLGen_auth_LoggedOut.TLdeserialize(stream, constructor, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
    }
}
