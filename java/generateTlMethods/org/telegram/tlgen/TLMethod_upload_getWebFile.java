// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;

public final class TLMethod_upload_getWebFile extends TLMethod<TLGen_upload_WebFile> {
    public static final int constructor = 0x24e6818d;

    public TLGen_InputWebFileLocation location;
    public int offset;
    public int limit;

    @Override
    public String getName() {
        return "upload.getWebFile";
    }

    @Override
    public TLGen_upload_WebFile deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLGen_upload_WebFile.TLdeserialize(stream, constructor, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        location.serializeToStream(stream);
        stream.writeInt32(offset);
        stream.writeInt32(limit);
    }
}
