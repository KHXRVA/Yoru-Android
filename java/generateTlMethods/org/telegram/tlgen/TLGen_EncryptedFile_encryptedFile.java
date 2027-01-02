// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

public class TLGen_EncryptedFile_encryptedFile extends TLGen_EncryptedFile {
    public static final int constructor = 0xa8008cd8;

    @Override
    public String getName() {
        return "encryptedFile";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        id = stream.readInt64(exception);
        access_hash = stream.readInt64(exception);
        size = stream.readInt64(exception);
        dc_id = stream.readInt32(exception);
        key_fingerprint = stream.readInt32(exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeInt64(id);
        stream.writeInt64(access_hash);
        stream.writeInt64(size);
        stream.writeInt32(dc_id);
        stream.writeInt32(key_fingerprint);
    }
}
