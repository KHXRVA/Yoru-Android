// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

public final class TLGen_auth_LoginToken_loginToken extends TLGen_auth_LoginToken {
    public static final int constructor = 0x629f1980;

    public int expires;
    public byte[] token;

    @Override
    public String getName() {
        return "auth.loginToken";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        expires = stream.readInt32(exception);
        token = stream.readByteArray(exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeInt32(expires);
        stream.writeByteArray(token);
    }
}
