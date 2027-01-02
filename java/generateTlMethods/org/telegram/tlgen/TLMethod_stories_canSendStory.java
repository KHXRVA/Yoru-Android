// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;

public final class TLMethod_stories_canSendStory extends TLMethod<TLGen_stories_CanSendStoryCount> {
    public static final int constructor = 0x30eb63f0;

    public TLGen_InputPeer peer;

    @Override
    public String getName() {
        return "stories.canSendStory";
    }

    @Override
    public TLGen_stories_CanSendStoryCount deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLGen_stories_CanSendStoryCount.TLdeserialize(stream, constructor, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        peer.serializeToStream(stream);
    }
}
