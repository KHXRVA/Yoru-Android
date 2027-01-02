// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;

public final class TLMethod_stories_sendReaction extends TLMethod<TLGen_Updates> {
    public static final int constructor = 0x7fd736b2;

    private int flags;
    public boolean add_to_recent;
    public TLGen_InputPeer peer;
    public int story_id;
    public TLRPC.Reaction reaction;

    @Override
    public String getName() {
        return "stories.sendReaction";
    }

    @Override
    public TLGen_Updates deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLGen_Updates.TLdeserialize(stream, constructor, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_0, add_to_recent);
        stream.writeInt32(flags);
        peer.serializeToStream(stream);
        stream.writeInt32(story_id);
        reaction.serializeToStream(stream);
    }
}
