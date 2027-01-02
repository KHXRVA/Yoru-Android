// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLRPC;

public final class TLGen_Update_updateSentStoryReaction extends TLGen_Update {
    public static final int constructor = 0x7d627683;

    public TLGen_Peer peer;
    public int story_id;
    public TLRPC.Reaction reaction;

    @Override
    public String getName() {
        return "updateSentStoryReaction";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        peer = TLGen_Peer.TLdeserialize(stream, stream.readInt32(exception), exception);
        story_id = stream.readInt32(exception);
        reaction = TLRPC.Reaction.TLdeserialize(stream, stream.readInt32(exception), exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        peer.serializeToStream(stream);
        stream.writeInt32(story_id);
        reaction.serializeToStream(stream);
    }
}
