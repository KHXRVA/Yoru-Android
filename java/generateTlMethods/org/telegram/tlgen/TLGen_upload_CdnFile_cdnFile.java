// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.NativeByteBuffer;
import org.telegram.tgnet.OutputSerializedData;

public final class TLGen_upload_CdnFile_cdnFile extends TLGen_upload_CdnFile {
    public static final int constructor = 0xa99fca4f;

    public NativeByteBuffer bytes;

    @Override
    public String getName() {
        return "upload.cdnFile";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        bytes = stream.readByteBuffer(exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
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
