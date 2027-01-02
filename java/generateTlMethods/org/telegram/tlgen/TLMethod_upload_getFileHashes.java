// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.Vector;

public final class TLMethod_upload_getFileHashes extends TLMethod<Vector<TLGen_FileHash>> {
    public static final int constructor = 0x9156982a;

    public TLGen_InputFileLocation location;
    public long offset;

    @Override
    public String getName() {
        return "upload.getFileHashes";
    }

    @Override
    public Vector<TLGen_FileHash> deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return Vector.TLDeserialize(stream, constructor, exception, TLGen_FileHash::TLdeserialize);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        location.serializeToStream(stream);
        stream.writeInt64(offset);
    }
}
