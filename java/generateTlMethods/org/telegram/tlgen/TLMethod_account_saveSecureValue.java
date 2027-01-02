// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;

public final class TLMethod_account_saveSecureValue extends TLMethod<TLGen_SecureValue> {
    public static final int constructor = 0x899fe31d;

    public TLGen_InputSecureValue value;
    public long secure_secret_id;

    @Override
    public String getName() {
        return "account.saveSecureValue";
    }

    @Override
    public TLGen_SecureValue deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLGen_SecureValue.TLdeserialize(stream, constructor, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        value.serializeToStream(stream);
        stream.writeInt64(secure_secret_id);
    }
}
