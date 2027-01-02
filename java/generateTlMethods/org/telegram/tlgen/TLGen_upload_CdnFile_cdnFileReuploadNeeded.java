// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

public final class TLGen_upload_CdnFile_cdnFileReuploadNeeded extends TLGen_upload_CdnFile {
    public static final int constructor = 0xeea8e46e;

    public byte[] request_token;

    @Override
    public String getName() {
        return "upload.cdnFileReuploadNeeded";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        request_token = stream.readByteArray(exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeByteArray(request_token);
    }
}
