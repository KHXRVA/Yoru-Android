// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

public final class TLGen_InputSecureFile_inputSecureFileUploaded extends TLGen_InputSecureFile {
    public static final int constructor = 0x3334b0f0;

    public long id;
    public int parts;
    public String md5_checksum;
    public byte[] file_hash;
    public byte[] secret;

    @Override
    public String getName() {
        return "inputSecureFileUploaded";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        id = stream.readInt64(exception);
        parts = stream.readInt32(exception);
        md5_checksum = stream.readString(exception);
        file_hash = stream.readByteArray(exception);
        secret = stream.readByteArray(exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeInt64(id);
        stream.writeInt32(parts);
        stream.writeString(md5_checksum);
        stream.writeByteArray(file_hash);
        stream.writeByteArray(secret);
    }
}
