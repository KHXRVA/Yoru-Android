// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;

public final class TLMethod_photos_getUserPhotos extends TLMethod<TLGen_photos_Photos> {
    public static final int constructor = 0x91cd32a8;

    public TLGen_InputUser user_id;
    public int offset;
    public long max_id;
    public int limit;

    @Override
    public String getName() {
        return "photos.getUserPhotos";
    }

    @Override
    public TLGen_photos_Photos deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLGen_photos_Photos.TLdeserialize(stream, constructor, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        user_id.serializeToStream(stream);
        stream.writeInt32(offset);
        stream.writeInt64(max_id);
        stream.writeInt32(limit);
    }
}
