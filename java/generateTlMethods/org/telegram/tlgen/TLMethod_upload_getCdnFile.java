// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;

public final class TLMethod_upload_getCdnFile extends TLMethod<TLGen_upload_CdnFile> {
    public static final int constructor = 0x395f69da;

    public byte[] file_token;
    public long offset;
    public int limit;

    @Override
    public String getName() {
        return "upload.getCdnFile";
    }

    @Override
    public TLGen_upload_CdnFile deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLGen_upload_CdnFile.TLdeserialize(stream, constructor, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeByteArray(file_token);
        stream.writeInt64(offset);
        stream.writeInt32(limit);
    }
}
