// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.Vector;

import java.util.ArrayList;

public final class TLMethod_stories_getStoriesViews extends TLMethod<TLGen_stories_StoryViews> {
    public static final int constructor = 0x28e16cc8;

    public TLGen_InputPeer peer;
    public ArrayList<Integer> id = new ArrayList<>();

    @Override
    public String getName() {
        return "stories.getStoriesViews";
    }

    @Override
    public TLGen_stories_StoryViews deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLGen_stories_StoryViews.TLdeserialize(stream, constructor, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        peer.serializeToStream(stream);
        Vector.serializeInt(stream, id);
    }
}
