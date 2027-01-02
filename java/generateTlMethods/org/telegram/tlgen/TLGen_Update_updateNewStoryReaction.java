// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLRPC;

public final class TLGen_Update_updateNewStoryReaction extends TLGen_Update {
    public static final int constructor = 0x1824e40b;

    public int story_id;
    public TLGen_Peer peer;
    public TLRPC.Reaction reaction;

    @Override
    public String getName() {
        return "updateNewStoryReaction";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        story_id = stream.readInt32(exception);
        peer = TLGen_Peer.TLdeserialize(stream, stream.readInt32(exception), exception);
        reaction = TLRPC.Reaction.TLdeserialize(stream, stream.readInt32(exception), exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeInt32(story_id);
        peer.serializeToStream(stream);
        reaction.serializeToStream(stream);
    }
}
