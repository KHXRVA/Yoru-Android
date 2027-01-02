// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;

import java.util.ArrayList;

public final class TLGen_photos_Photo extends TLObject {
    public static final int constructor = 0x20212ca8;

    public TLRPC.Photo photo;
    public ArrayList<TLGen_User> users = new ArrayList<>();

    public static TLGen_photos_Photo TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        final TLGen_photos_Photo result = TLGen_photos_Photo.constructor != constructor ? null : new TLGen_photos_Photo();
        return TLdeserialize("photos.photo", result, stream, constructor, exception);
    }

    @Override
    public String getName() {
        return "photos.photo";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        photo = TLRPC.Photo.TLdeserialize(stream, stream.readInt32(exception), exception);
        users = Vector.deserialize(stream, TLGen_User::TLdeserialize, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        photo.serializeToStream(stream);
        Vector.serialize(stream, users);
    }
}
