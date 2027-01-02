// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

public final class TLGen_stories_CanSendStoryCount extends TLObject {
    public static final int constructor = 0xc387c04e;

    public int count_remains;

    public static TLGen_stories_CanSendStoryCount TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        final TLGen_stories_CanSendStoryCount result = TLGen_stories_CanSendStoryCount.constructor != constructor ? null : new TLGen_stories_CanSendStoryCount();
        return TLdeserialize("stories.canSendStoryCount", result, stream, constructor, exception);
    }

    @Override
    public String getName() {
        return "stories.canSendStoryCount";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        count_remains = stream.readInt32(exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeInt32(count_remains);
    }
}
