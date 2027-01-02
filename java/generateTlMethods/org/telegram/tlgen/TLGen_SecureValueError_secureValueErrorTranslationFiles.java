// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.Vector;

import java.util.ArrayList;

public final class TLGen_SecureValueError_secureValueErrorTranslationFiles extends TLGen_SecureValueError {
    public static final int constructor = 0x34636dd8;

    public TLGen_SecureValueType type;
    public ArrayList<byte[]> file_hash = new ArrayList<>();
    public String text;

    @Override
    public String getName() {
        return "secureValueErrorTranslationFiles";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        type = TLGen_SecureValueType.TLdeserialize(stream, stream.readInt32(exception), exception);
        file_hash = Vector.deserializeByteArray(stream, exception);
        text = stream.readString(exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        type.serializeToStream(stream);
        Vector.serializeByteArray(stream, file_hash);
        stream.writeString(text);
    }
}
