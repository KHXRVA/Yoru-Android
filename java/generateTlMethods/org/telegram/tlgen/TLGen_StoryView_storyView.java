// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLRPC;

public final class TLGen_StoryView_storyView extends TLGen_StoryView {
    public static final int constructor = 0xb0bdeac5;

    private int flags;

    @Override
    public String getName() {
        return "storyView";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        flags = stream.readInt32(exception);
        blocked = hasFlag(flags, FLAG_0);
        blocked_my_stories_from = hasFlag(flags, FLAG_1);
        user_id = stream.readInt64(exception);
        date = stream.readInt32(exception);
        if (hasFlag(flags, FLAG_2)) {
            reaction = TLRPC.Reaction.TLdeserialize(stream, stream.readInt32(exception), exception);
        }
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_0, blocked);
        flags = setFlag(flags, FLAG_1, blocked_my_stories_from);
        stream.writeInt32(flags);
        stream.writeInt64(user_id);
        stream.writeInt32(date);
        if (hasFlag(flags, FLAG_2)) {
            reaction.serializeToStream(stream);
        }
    }
}
