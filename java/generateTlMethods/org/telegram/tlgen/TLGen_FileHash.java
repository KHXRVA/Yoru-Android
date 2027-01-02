// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

public final class TLGen_FileHash extends TLObject {
    public static final int constructor = 0xf39b035c;

    public long offset;
    public int limit;
    public byte[] hash;

    public static TLGen_FileHash TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        final TLGen_FileHash result = TLGen_FileHash.constructor != constructor ? null : new TLGen_FileHash();
        return TLdeserialize("fileHash", result, stream, constructor, exception);
    }

    @Override
    public String getName() {
        return "fileHash";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        offset = stream.readInt64(exception);
        limit = stream.readInt32(exception);
        hash = stream.readByteArray(exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeInt64(offset);
        stream.writeInt32(limit);
        stream.writeByteArray(hash);
    }
}
