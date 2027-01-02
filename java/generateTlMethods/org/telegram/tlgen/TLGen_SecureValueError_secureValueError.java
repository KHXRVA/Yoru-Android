// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

public final class TLGen_SecureValueError_secureValueError extends TLGen_SecureValueError {
    public static final int constructor = 0x869d758f;

    public TLGen_SecureValueType type;
    public byte[] hash;
    public String text;

    @Override
    public String getName() {
        return "secureValueError";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        type = TLGen_SecureValueType.TLdeserialize(stream, stream.readInt32(exception), exception);
        hash = stream.readByteArray(exception);
        text = stream.readString(exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        type.serializeToStream(stream);
        stream.writeByteArray(hash);
        stream.writeString(text);
    }
}
