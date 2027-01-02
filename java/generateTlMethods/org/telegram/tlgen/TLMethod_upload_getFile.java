// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;

public final class TLMethod_upload_getFile extends TLMethod<TLGen_upload_File> {
    public static final int constructor = 0xbe5335be;

    private int flags;
    public boolean precise;
    public boolean cdn_supported;
    public TLGen_InputFileLocation location;
    public long offset;
    public int limit;

    @Override
    public String getName() {
        return "upload.getFile";
    }

    @Override
    public TLGen_upload_File deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLGen_upload_File.TLdeserialize(stream, constructor, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_0, precise);
        flags = setFlag(flags, FLAG_1, cdn_supported);
        stream.writeInt32(flags);
        location.serializeToStream(stream);
        stream.writeInt64(offset);
        stream.writeInt32(limit);
    }
}
