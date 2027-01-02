// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;

public final class TLMethod_stories_getAllStories extends TLMethod<TLGen_stories_AllStories> {
    public static final int constructor = 0xeeb0d625;

    private int flags;
    public boolean next;
    public boolean hidden;
    public String state;

    @Override
    public String getName() {
        return "stories.getAllStories";
    }

    @Override
    public TLGen_stories_AllStories deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLGen_stories_AllStories.TLdeserialize(stream, constructor, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_1, next);
        flags = setFlag(flags, FLAG_2, hidden);
        flags = setFlag(flags, FLAG_0, state != null);
        stream.writeInt32(flags);
        if (hasFlag(flags, FLAG_0)) {
            stream.writeString(state);
        }
    }
}
