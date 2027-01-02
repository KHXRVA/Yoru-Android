// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.tl.TL_stories;

public final class TLGen_StoryView_storyViewPublicRepost extends TLGen_StoryView {
    public static final int constructor = 0xbd74cf49;

    private int flags;

    @Override
    public String getName() {
        return "storyViewPublicRepost";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        flags = stream.readInt32(exception);
        blocked = hasFlag(flags, FLAG_0);
        blocked_my_stories_from = hasFlag(flags, FLAG_1);
        peer_id = TLGen_Peer.TLdeserialize(stream, stream.readInt32(exception), exception);
        story = TL_stories.StoryItem.TLdeserialize(stream, stream.readInt32(exception), exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_0, blocked);
        flags = setFlag(flags, FLAG_1, blocked_my_stories_from);
        stream.writeInt32(flags);
        peer_id.serializeToStream(stream);
        story.serializeToStream(stream);
    }
}
