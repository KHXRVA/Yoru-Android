// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;

public final class TLMethod_photos_updateProfilePhoto extends TLMethod<TLGen_photos_Photo> {
    public static final int constructor = 0x9e82039;

    private int flags;
    public boolean fallback;
    public TLGen_InputUser bot;
    public TLGen_InputPhoto id;

    @Override
    public String getName() {
        return "photos.updateProfilePhoto";
    }

    @Override
    public TLGen_photos_Photo deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLGen_photos_Photo.TLdeserialize(stream, constructor, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_0, fallback);
        flags = setFlag(flags, FLAG_1, bot != null);
        stream.writeInt32(flags);
        if (hasFlag(flags, FLAG_1)) {
            bot.serializeToStream(stream);
        }
        id.serializeToStream(stream);
    }
}
