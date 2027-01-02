// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;

public final class TLMethod_stories_getPeerStories extends TLMethod<TLGen_stories_PeerStories> {
    public static final int constructor = 0x2c4ada50;

    public TLGen_InputPeer peer;

    @Override
    public String getName() {
        return "stories.getPeerStories";
    }

    @Override
    public TLGen_stories_PeerStories deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLGen_stories_PeerStories.TLdeserialize(stream, constructor, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        peer.serializeToStream(stream);
    }
}
