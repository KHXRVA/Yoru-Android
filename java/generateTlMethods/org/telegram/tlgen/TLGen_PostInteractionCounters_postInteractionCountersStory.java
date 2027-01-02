// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

public final class TLGen_PostInteractionCounters_postInteractionCountersStory extends TLGen_PostInteractionCounters {
    public static final int constructor = 0x8a480e27;

    public int story_id;
    public int views;
    public int forwards;
    public int reactions;

    @Override
    public String getName() {
        return "postInteractionCountersStory";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        story_id = stream.readInt32(exception);
        views = stream.readInt32(exception);
        forwards = stream.readInt32(exception);
        reactions = stream.readInt32(exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeInt32(story_id);
        stream.writeInt32(views);
        stream.writeInt32(forwards);
        stream.writeInt32(reactions);
    }
}
