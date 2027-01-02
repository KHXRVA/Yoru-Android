// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;

public final class TLMethod_stories_getStoryViewsList extends TLMethod<TLGen_stories_StoryViewsList> {
    public static final int constructor = 0x7ed23c57;

    private int flags;
    public boolean just_contacts;
    public boolean reactions_first;
    public boolean forwards_first;
    public TLGen_InputPeer peer;
    public String q;
    public int id;
    public String offset;
    public int limit;

    @Override
    public String getName() {
        return "stories.getStoryViewsList";
    }

    @Override
    public TLGen_stories_StoryViewsList deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLGen_stories_StoryViewsList.TLdeserialize(stream, constructor, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_0, just_contacts);
        flags = setFlag(flags, FLAG_2, reactions_first);
        flags = setFlag(flags, FLAG_3, forwards_first);
        flags = setFlag(flags, FLAG_1, q != null);
        stream.writeInt32(flags);
        peer.serializeToStream(stream);
        if (hasFlag(flags, FLAG_1)) {
            stream.writeString(q);
        }
        stream.writeInt32(id);
        stream.writeString(offset);
        stream.writeInt32(limit);
    }
}
