// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

public final class TLGen_SecureValueError_secureValueErrorData extends TLGen_SecureValueError {
    public static final int constructor = 0xe8a40bd9;

    public TLGen_SecureValueType type;
    public byte[] data_hash;
    public String field;
    public String text;

    @Override
    public String getName() {
        return "secureValueErrorData";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        type = TLGen_SecureValueType.TLdeserialize(stream, stream.readInt32(exception), exception);
        data_hash = stream.readByteArray(exception);
        field = stream.readString(exception);
        text = stream.readString(exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        type.serializeToStream(stream);
        stream.writeByteArray(data_hash);
        stream.writeString(field);
        stream.writeString(text);
    }
}
