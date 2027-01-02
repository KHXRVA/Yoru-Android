// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;

public final class TLMethod_photos_uploadContactProfilePhoto extends TLMethod<TLGen_photos_Photo> {
    public static final int constructor = 0xe14c4a71;

    public int flags;
    public boolean suggest;
    public boolean save;
    public TLGen_InputUser user_id;
    public TLGen_InputFile file;
    public TLGen_InputFile video;
    public double video_start_ts;
    public TLRPC.VideoSize video_emoji_markup;

    @Override
    public String getName() {
        return "photos.uploadContactProfilePhoto";
    }

    @Override
    public TLGen_photos_Photo deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLGen_photos_Photo.TLdeserialize(stream, constructor, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_3, suggest);
        flags = setFlag(flags, FLAG_4, save);
        flags = setFlag(flags, FLAG_0, file != null);
        flags = setFlag(flags, FLAG_1, video != null);
        flags = setFlag(flags, FLAG_5, video_emoji_markup != null);
        stream.writeInt32(flags);
        user_id.serializeToStream(stream);
        if (hasFlag(flags, FLAG_0)) {
            file.serializeToStream(stream);
        }
        if (hasFlag(flags, FLAG_1)) {
            video.serializeToStream(stream);
        }
        if (hasFlag(flags, FLAG_2)) {
            stream.writeDouble(video_start_ts);
        }
        if (hasFlag(flags, FLAG_5)) {
            video_emoji_markup.serializeToStream(stream);
        }
    }
}
