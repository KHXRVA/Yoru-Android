// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

public final class TLGen_Update_updatePeerBlocked extends TLGen_Update {
    public static final int constructor = 0xebe07752;

    private int flags;
    public boolean blocked;
    public boolean blocked_my_stories_from;
    public TLGen_Peer peer_id;

    @Override
    public String getName() {
        return "updatePeerBlocked";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        flags = stream.readInt32(exception);
        blocked = hasFlag(flags, FLAG_0);
        blocked_my_stories_from = hasFlag(flags, FLAG_1);
        peer_id = TLGen_Peer.TLdeserialize(stream, stream.readInt32(exception), exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_0, blocked);
        flags = setFlag(flags, FLAG_1, blocked_my_stories_from);
        stream.writeInt32(flags);
        peer_id.serializeToStream(stream);
    }
}
