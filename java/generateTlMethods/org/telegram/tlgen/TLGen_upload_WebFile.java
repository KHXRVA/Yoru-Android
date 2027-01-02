// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.NativeByteBuffer;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

public final class TLGen_upload_WebFile extends TLObject {
    public static final int constructor = 0x21e753bc;

    public int size;
    public String mime_type;
    public TLGen_storage_FileType file_type;
    public int mtime;
    public NativeByteBuffer bytes;

    public static TLGen_upload_WebFile TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        final TLGen_upload_WebFile result = TLGen_upload_WebFile.constructor != constructor ? null : new TLGen_upload_WebFile();
        return TLdeserialize("upload.webFile", result, stream, constructor, exception);
    }

    @Override
    public String getName() {
        return "upload.webFile";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        size = stream.readInt32(exception);
        mime_type = stream.readString(exception);
        file_type = TLGen_storage_FileType.TLdeserialize(stream, stream.readInt32(exception), exception);
        mtime = stream.readInt32(exception);
        bytes = stream.readByteBuffer(exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeInt32(size);
        stream.writeString(mime_type);
        file_type.serializeToStream(stream);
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
