// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

public final class TLGen_InputEncryptedFile_inputEncryptedFileUploaded extends TLGen_InputEncryptedFile {
    public static final int constructor = 0x64bd0306;

    @Override
    public String getName() {
        return "inputEncryptedFileUploaded";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        id = stream.readInt64(exception);
        parts = stream.readInt32(exception);
        md5_checksum = stream.readString(exception);
        key_fingerprint = stream.readInt32(exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeInt64(id);
        stream.writeInt32(parts);
        stream.writeString(md5_checksum);
        stream.writeInt32(key_fingerprint);
    }
}
