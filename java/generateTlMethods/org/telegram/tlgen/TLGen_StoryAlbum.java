// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

public final class TLGen_StoryAlbum extends TLObject {
    public static final int constructor = 0x9325705a;

    private int flags;
    public int album_id;
    public String title;
    public TLRPC.Photo icon_photo;
    public TLRPC.Document icon_video;

    public static TLGen_StoryAlbum TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        final TLGen_StoryAlbum result = TLGen_StoryAlbum.constructor != constructor ? null : new TLGen_StoryAlbum();
        return TLdeserialize("storyAlbum", result, stream, constructor, exception);
    }

    @Override
    public String getName() {
        return "storyAlbum";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        flags = stream.readInt32(exception);
        album_id = stream.readInt32(exception);
        title = stream.readString(exception);
        if (hasFlag(flags, FLAG_0)) {
            icon_photo = TLRPC.Photo.TLdeserialize(stream, stream.readInt32(exception), exception);
        }
        if (hasFlag(flags, FLAG_1)) {
            icon_video = TLRPC.Document.TLdeserialize(stream, stream.readInt32(exception), exception);
        }
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_0, icon_photo != null);
        flags = setFlag(flags, FLAG_1, icon_video != null);
        stream.writeInt32(flags);
        stream.writeInt32(album_id);
        stream.writeString(title);
        if (hasFlag(flags, FLAG_0)) {
            icon_photo.serializeToStream(stream);
        }
        if (hasFlag(flags, FLAG_1)) {
            icon_video.serializeToStream(stream);
        }
    }
}
