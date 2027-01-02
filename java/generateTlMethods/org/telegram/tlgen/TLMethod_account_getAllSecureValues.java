// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.Vector;

public final class TLMethod_account_getAllSecureValues extends TLMethod<Vector<TLGen_SecureValue>> {
    public static final int constructor = 0xb288bc7d;

    @Override
    public String getName() {
        return "account.getAllSecureValues";
    }

    @Override
    public Vector<TLGen_SecureValue> deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return Vector.TLDeserialize(stream, constructor, exception, TLGen_SecureValue::TLdeserialize);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
    }
}
