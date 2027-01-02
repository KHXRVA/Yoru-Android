// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;

public final class TLMethod_stories_getPinnedStories extends TLMethod<TLGen_stories_Stories> {
    public static final int constructor = 0x5821a5dc;

    public TLGen_InputPeer peer;
    public int offset_id;
    public int limit;

    @Override
    public String getName() {
        return "stories.getPinnedStories";
    }

    @Override
    public TLGen_stories_Stories deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLGen_stories_Stories.TLdeserialize(stream, constructor, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        peer.serializeToStream(stream);
        stream.writeInt32(offset_id);
        stream.writeInt32(limit);
    }
}
