// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

public final class TLGen_stories_AllStories_allStoriesNotModified extends TLGen_stories_AllStories {
    public static final int constructor = 0x1158fe3e;

    private int flags;
    public String state;
    public TLGen_StoriesStealthMode stealth_mode;

    @Override
    public String getName() {
        return "stories.allStoriesNotModified";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        flags = stream.readInt32(exception);
        state = stream.readString(exception);
        stealth_mode = TLGen_StoriesStealthMode.TLdeserialize(stream, stream.readInt32(exception), exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeInt32(flags);
        stream.writeString(state);
        stealth_mode.serializeToStream(stream);
    }
}
