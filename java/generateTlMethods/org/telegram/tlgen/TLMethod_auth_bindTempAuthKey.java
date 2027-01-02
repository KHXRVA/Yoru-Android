// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLEnumObject;
import org.telegram.tgnet.TLMethod;

public final class TLMethod_auth_bindTempAuthKey extends TLMethod<TLEnumObject<TLGen_Bool>> {
    public static final int constructor = 0xcdd42a05;

    public long perm_auth_key_id;
    public long nonce;
    public int expires_at;
    public byte[] encrypted_message;

    @Override
    public String getName() {
        return "auth.bindTempAuthKey";
    }

    @Override
    public TLEnumObject<TLGen_Bool> deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLEnumObject.TLdeserialize(stream, constructor, exception, TLGen_Bool::TLdeserialize);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeInt64(perm_auth_key_id);
        stream.writeInt64(nonce);
        stream.writeInt32(expires_at);
        stream.writeByteArray(encrypted_message);
    }
}
