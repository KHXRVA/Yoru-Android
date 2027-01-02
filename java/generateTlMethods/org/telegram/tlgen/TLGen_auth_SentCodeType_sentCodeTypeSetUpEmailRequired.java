// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

public final class TLGen_auth_SentCodeType_sentCodeTypeSetUpEmailRequired extends TLGen_auth_SentCodeType {
    public static final int constructor = 0xa5491dea;

    private int flags;
    public boolean apple_signin_allowed;

    @Override
    public String getName() {
        return "auth.sentCodeTypeSetUpEmailRequired";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        flags = stream.readInt32(exception);
        apple_signin_allowed = hasFlag(flags, FLAG_0);
        google_signin_allowed = hasFlag(flags, FLAG_1);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_0, apple_signin_allowed);
        flags = setFlag(flags, FLAG_1, google_signin_allowed);
        stream.writeInt32(flags);
    }
}
