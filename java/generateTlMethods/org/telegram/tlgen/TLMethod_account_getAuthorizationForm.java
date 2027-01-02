// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;

public final class TLMethod_account_getAuthorizationForm extends TLMethod<TLGen_account_AuthorizationForm> {
    public static final int constructor = 0xa929597a;

    public long bot_id;
    public String scope;
    public String public_key;

    @Override
    public String getName() {
        return "account.getAuthorizationForm";
    }

    @Override
    public TLGen_account_AuthorizationForm deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLGen_account_AuthorizationForm.TLdeserialize(stream, constructor, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeInt64(bot_id);
        stream.writeString(scope);
        stream.writeString(public_key);
    }
}
