// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;

public class TLGen_StoryViews_storyViews extends TLGen_StoryViews {
    public static final int constructor = 0x8d595cd6;

    int flags;

    @Override
    public String getName() {
        return "storyViews";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        flags = stream.readInt32(exception);
        has_viewers = hasFlag(flags, FLAG_1);
        views_count = stream.readInt32(exception);
        if (hasFlag(flags, FLAG_2)) {
            forwards_count = stream.readInt32(exception);
        }
        if (hasFlag(flags, FLAG_3)) {
            reactions = Vector.deserialize(stream, TLRPC.ReactionCount::TLdeserialize, exception);
        }
        if (hasFlag(flags, FLAG_4)) {
            reactions_count = stream.readInt32(exception);
        }
        if (hasFlag(flags, FLAG_0)) {
            recent_viewers = Vector.deserializeLong(stream, exception);
        }
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_1, has_viewers);
        stream.writeInt32(flags);
        stream.writeInt32(views_count);
        if (hasFlag(flags, FLAG_2)) {
            stream.writeInt32(forwards_count);
        }
        if (hasFlag(flags, FLAG_3)) {
            Vector.serialize(stream, reactions);
        }
        if (hasFlag(flags, FLAG_4)) {
            stream.writeInt32(reactions_count);
        }
        if (hasFlag(flags, FLAG_0)) {
            Vector.serializeLong(stream, recent_viewers);
        }
    }
}
