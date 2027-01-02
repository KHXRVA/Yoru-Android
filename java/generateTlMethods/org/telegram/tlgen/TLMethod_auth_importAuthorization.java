// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;

public final class TLMethod_auth_importAuthorization extends TLMethod<TLGen_auth_Authorization> {
    public static final int constructor = 0xa57a7dad;

    public long id;
    public byte[] bytes;

    @Override
    public String getName() {
        return "auth.importAuthorization";
    }

    @Override
    public TLGen_auth_Authorization deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLGen_auth_Authorization.TLdeserialize(stream, constructor, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeInt64(id);
        stream.writeByteArray(bytes);
    }
}
