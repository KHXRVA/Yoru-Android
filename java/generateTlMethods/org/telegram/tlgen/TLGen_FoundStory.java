// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.tl.TL_stories;

public final class TLGen_FoundStory extends TLObject {
    public static final int constructor = 0xe87acbc0;

    public TLGen_Peer peer;
    public TL_stories.StoryItem storyItem;

    public static TLGen_FoundStory TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        final TLGen_FoundStory result = TLGen_FoundStory.constructor != constructor ? null : new TLGen_FoundStory();
        return TLdeserialize("foundStory", result, stream, constructor, exception);
    }

    @Override
    public String getName() {
        return "foundStory";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        peer = TLGen_Peer.TLdeserialize(stream, stream.readInt32(exception), exception);
        storyItem = TL_stories.StoryItem.TLdeserialize(stream, stream.readInt32(exception), exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        peer.serializeToStream(stream);
        storyItem.serializeToStream(stream);
    }
}
