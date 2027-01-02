// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.Vector;

import java.util.ArrayList;

public final class TLMethod_account_getSecureValue extends TLMethod<Vector<TLGen_SecureValue>> {
    public static final int constructor = 0x73665bc2;

    public ArrayList<TLGen_SecureValueType> types = new ArrayList<>();

    @Override
    public String getName() {
        return "account.getSecureValue";
    }

    @Override
    public Vector<TLGen_SecureValue> deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return Vector.TLDeserialize(stream, constructor, exception, TLGen_SecureValue::TLdeserialize);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        Vector.serializeEnum(stream, types);
    }
}
