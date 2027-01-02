// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.Vector;

import java.util.ArrayList;

public final class TLMethod_photos_deletePhotos extends TLMethod<Vector<Vector.Long>> {
    public static final int constructor = 0x87cf7f2f;

    public ArrayList<TLGen_InputPhoto> id = new ArrayList<>();

    @Override
    public String getName() {
        return "photos.deletePhotos";
    }

    @Override
    public Vector<Vector.Long> deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return Vector.TLDeserializeLong(stream, constructor, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        Vector.serialize(stream, id);
    }
}
