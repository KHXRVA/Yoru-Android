// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.tl.TL_stories;

public final class TLGen_PublicForward_publicForwardStory extends TLGen_PublicForward {
    public static final int constructor = 0xedf3add0;

    public TLGen_Peer peer;
    public TL_stories.StoryItem story;

    @Override
    public String getName() {
        return "publicForwardStory";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        peer = TLGen_Peer.TLdeserialize(stream, stream.readInt32(exception), exception);
        story = TL_stories.StoryItem.TLdeserialize(stream, stream.readInt32(exception), exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        peer.serializeToStream(stream);
        story.serializeToStream(stream);
    }
}
