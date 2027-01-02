// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.NativeByteBuffer;
import org.telegram.tgnet.OutputSerializedData;

public final class TLGen_upload_File_file extends TLGen_upload_File {
    public static final int constructor = 0x96a18d5;

    public TLGen_storage_FileType type;
    public int mtime;
    public NativeByteBuffer bytes;

    @Override
    public String getName() {
        return "upload.file";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        type = TLGen_storage_FileType.TLdeserialize(stream, stream.readInt32(exception), exception);
        mtime = stream.readInt32(exception);
        bytes = stream.readByteBuffer(exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        type.serializeToStream(stream);
        stream.writeInt32(mtime);
        stream.writeByteBuffer(bytes);
    }

    @Override
    public void freeResources() {
        if (disableFree) {
            return;
        }
        if (bytes != null) {
            bytes.reuse();
            bytes = null;
        }
    }
}
