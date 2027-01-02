// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;

public final class TLGen_photos_Photos_photos extends TLGen_photos_Photos {
    public static final int constructor = 0x8dca6aa5;

    @Override
    public String getName() {
        return "photos.photos";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        photos = Vector.deserialize(stream, TLRPC.Photo::TLdeserialize, exception);
        users = Vector.deserialize(stream, TLGen_User::TLdeserialize, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        Vector.serialize(stream, photos);
        Vector.serialize(stream, users);
    }
}
