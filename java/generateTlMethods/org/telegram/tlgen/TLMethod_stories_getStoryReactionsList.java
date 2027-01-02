// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;

public final class TLMethod_stories_getStoryReactionsList extends TLMethod<TLGen_stories_StoryReactionsList> {
    public static final int constructor = 0xb9b2881f;

    private int flags;
    public boolean forwards_first;
    public TLGen_InputPeer peer;
    public int id;
    public TLRPC.Reaction reaction;
    public String offset;
    public int limit;

    @Override
    public String getName() {
        return "stories.getStoryReactionsList";
    }

    @Override
    public TLGen_stories_StoryReactionsList deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLGen_stories_StoryReactionsList.TLdeserialize(stream, constructor, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_2, forwards_first);
        flags = setFlag(flags, FLAG_0, reaction != null);
        flags = setFlag(flags, FLAG_1, offset != null);
        stream.writeInt32(flags);
        peer.serializeToStream(stream);
        stream.writeInt32(id);
        if (hasFlag(flags, FLAG_0)) {
            reaction.serializeToStream(stream);
        }
        if (hasFlag(flags, FLAG_1)) {
            stream.writeString(offset);
        }
        stream.writeInt32(limit);
    }
}
