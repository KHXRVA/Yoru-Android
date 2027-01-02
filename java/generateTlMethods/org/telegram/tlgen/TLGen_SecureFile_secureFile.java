// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

public class TLGen_SecureFile_secureFile extends TLGen_SecureFile {
    public static final int constructor = 0x7d09c27e;

    public long id;
    public long access_hash;
    public long size;
    public int dc_id;
    public int date;
    public byte[] file_hash;
    public byte[] secret;

    @Override
    public String getName() {
        return "secureFile";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        id = stream.readInt64(exception);
        access_hash = stream.readInt64(exception);
        size = stream.readInt64(exception);
        dc_id = stream.readInt32(exception);
        date = stream.readInt32(exception);
        file_hash = stream.readByteArray(exception);
        secret = stream.readByteArray(exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeInt64(id);
        stream.writeInt64(access_hash);
        stream.writeInt64(size);
        stream.writeInt32(dc_id);
        stream.writeInt32(date);
        stream.writeByteArray(file_hash);
        stream.writeByteArray(secret);
    }
}
