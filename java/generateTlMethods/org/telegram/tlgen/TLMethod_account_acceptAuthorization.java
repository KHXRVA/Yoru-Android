// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLEnumObject;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.Vector;

import java.util.ArrayList;

public final class TLMethod_account_acceptAuthorization extends TLMethod<TLEnumObject<TLGen_Bool>> {
    public static final int constructor = 0xf3ed4c73;

    public long bot_id;
    public String scope;
    public String public_key;
    public ArrayList<TLGen_SecureValueHash> value_hashes = new ArrayList<>();
    public TLGen_SecureCredentialsEncrypted credentials;

    @Override
    public String getName() {
        return "account.acceptAuthorization";
    }

    @Override
    public TLEnumObject<TLGen_Bool> deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLEnumObject.TLdeserialize(stream, constructor, exception, TLGen_Bool::TLdeserialize);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeInt64(bot_id);
        stream.writeString(scope);
        stream.writeString(public_key);
        Vector.serialize(stream, value_hashes);
        credentials.serializeToStream(stream);
    }
}
