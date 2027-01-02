// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;

public final class TLMethod_auth_importLoginToken extends TLMethod<TLGen_auth_LoginToken> {
    public static final int constructor = 0x95ac5ce4;

    public byte[] token;

    @Override
    public String getName() {
        return "auth.importLoginToken";
    }

    @Override
    public TLGen_auth_LoginToken deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLGen_auth_LoginToken.TLdeserialize(stream, constructor, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeByteArray(token);
    }
}
