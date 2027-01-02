// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.Vector;

import java.util.ArrayList;

public final class TLGen_upload_File_fileCdnRedirect extends TLGen_upload_File {
    public static final int constructor = 0xf18cda44;

    public int dc_id;
    public byte[] file_token;
    public byte[] encryption_key;
    public byte[] encryption_iv;
    public ArrayList<TLGen_FileHash> file_hashes = new ArrayList<>();

    @Override
    public String getName() {
        return "upload.fileCdnRedirect";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        dc_id = stream.readInt32(exception);
        file_token = stream.readByteArray(exception);
        encryption_key = stream.readByteArray(exception);
        encryption_iv = stream.readByteArray(exception);
        file_hashes = Vector.deserialize(stream, TLGen_FileHash::TLdeserialize, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeInt32(dc_id);
        stream.writeByteArray(file_token);
        stream.writeByteArray(encryption_key);
        stream.writeByteArray(encryption_iv);
        Vector.serialize(stream, file_hashes);
    }
}
