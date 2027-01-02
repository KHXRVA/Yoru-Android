// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

public final class TLGen_SecureValueError_secureValueErrorTranslationFile extends TLGen_SecureValueError {
    public static final int constructor = 0xa1144770;

    public TLGen_SecureValueType type;
    public byte[] file_hash;
    public String text;

    @Override
    public String getName() {
        return "secureValueErrorTranslationFile";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        type = TLGen_SecureValueType.TLdeserialize(stream, stream.readInt32(exception), exception);
        file_hash = stream.readByteArray(exception);
        text = stream.readString(exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        type.serializeToStream(stream);
        stream.writeByteArray(file_hash);
        stream.writeString(text);
    }
}
