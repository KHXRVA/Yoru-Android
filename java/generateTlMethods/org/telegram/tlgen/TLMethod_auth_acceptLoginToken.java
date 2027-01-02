// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;

public final class TLMethod_auth_acceptLoginToken extends TLMethod<TLGen_Authorization> {
    public static final int constructor = 0xe894ad4d;

    public byte[] token;

    @Override
    public String getName() {
        return "auth.acceptLoginToken";
    }

    @Override
    public TLGen_Authorization deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLGen_Authorization.TLdeserialize(stream, constructor, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeByteArray(token);
    }
}
