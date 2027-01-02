// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;

public final class TLMethod_auth_finishPasskeyLogin extends TLMethod<TLGen_auth_Authorization> {
    public static final int constructor = 0x9857ad07;

    public int flags;
    public TLGen_InputPasskeyCredential credential;
    public int from_dc_id;
    public long from_auth_key_id;

    @Override
    public String getName() {
        return "auth.finishPasskeyLogin";
    }

    @Override
    public TLGen_auth_Authorization deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLGen_auth_Authorization.TLdeserialize(stream, constructor, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeInt32(flags);
        credential.serializeToStream(stream);
        if (hasFlag(flags, FLAG_0)) {
            stream.writeInt32(from_dc_id);
            stream.writeInt64(from_auth_key_id);
        }
    }
}
