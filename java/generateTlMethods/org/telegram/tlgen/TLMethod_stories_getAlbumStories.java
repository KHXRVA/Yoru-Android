// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;

public final class TLMethod_stories_getAlbumStories extends TLMethod<TLGen_stories_Stories> {
    public static final int constructor = 0xac806d61;

    public TLGen_InputPeer peer;
    public int album_id;
    public int offset;
    public int limit;

    @Override
    public String getName() {
        return "stories.getAlbumStories";
    }

    @Override
    public TLGen_stories_Stories deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLGen_stories_Stories.TLdeserialize(stream, constructor, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        peer.serializeToStream(stream);
        stream.writeInt32(album_id);
        stream.writeInt32(offset);
        stream.writeInt32(limit);
    }
}
