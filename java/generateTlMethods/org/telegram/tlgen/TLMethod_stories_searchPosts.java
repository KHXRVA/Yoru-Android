// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;

public final class TLMethod_stories_searchPosts extends TLMethod<TLGen_stories_FoundStories> {
    public static final int constructor = 0xd1810907;

    private int flags;
    public String hashtag;
    public TLGen_MediaArea area;
    public TLGen_InputPeer peer;
    public String offset;
    public int limit;

    @Override
    public String getName() {
        return "stories.searchPosts";
    }

    @Override
    public TLGen_stories_FoundStories deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLGen_stories_FoundStories.TLdeserialize(stream, constructor, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_0, hashtag != null);
        flags = setFlag(flags, FLAG_1, area != null);
        flags = setFlag(flags, FLAG_2, peer != null);
        stream.writeInt32(flags);
        if (hasFlag(flags, FLAG_0)) {
            stream.writeString(hashtag);
        }
        if (hasFlag(flags, FLAG_1)) {
            area.serializeToStream(stream);
        }
        if (hasFlag(flags, FLAG_2)) {
            peer.serializeToStream(stream);
        }
        stream.writeString(offset);
        stream.writeInt32(limit);
    }
}
