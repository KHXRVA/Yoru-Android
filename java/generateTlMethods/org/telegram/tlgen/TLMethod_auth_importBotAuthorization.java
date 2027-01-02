// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;

public final class TLMethod_auth_importBotAuthorization extends TLMethod<TLGen_auth_Authorization> {
    public static final int constructor = 0x67a3ff2c;

    public int flags;
    public int api_id;
    public String api_hash;
    public String bot_auth_token;

    @Override
    public String getName() {
        return "auth.importBotAuthorization";
    }

    @Override
    public TLGen_auth_Authorization deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLGen_auth_Authorization.TLdeserialize(stream, constructor, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeInt32(flags);
        stream.writeInt32(api_id);
        stream.writeString(api_hash);
        stream.writeString(bot_auth_token);
    }
}
