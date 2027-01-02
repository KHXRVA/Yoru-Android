// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

public final class TLGen_Update_updateMessageReactions extends TLGen_Update {
    public static final int constructor = 0x1e297bfa;

    private int flags;
    public TLGen_Peer peer;
    public int msg_id;
    public int top_msg_id;
    public TLGen_Peer saved_peer_id;
    public TLGen_MessageReactions reactions;
    public boolean updateUnreadState = true;

    @Override
    public String getName() {
        return "updateMessageReactions";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        flags = stream.readInt32(exception);
        peer = TLGen_Peer.TLdeserialize(stream, stream.readInt32(exception), exception);
        msg_id = stream.readInt32(exception);
        if (hasFlag(flags, FLAG_0)) {
            top_msg_id = stream.readInt32(exception);
        }
        if (hasFlag(flags, FLAG_1)) {
            saved_peer_id = TLGen_Peer.TLdeserialize(stream, stream.readInt32(exception), exception);
        }
        reactions = TLGen_MessageReactions.TLdeserialize(stream, stream.readInt32(exception), exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_1, saved_peer_id != null);
        stream.writeInt32(flags);
        peer.serializeToStream(stream);
        stream.writeInt32(msg_id);
        if (hasFlag(flags, FLAG_0)) {
            stream.writeInt32(top_msg_id);
        }
        if (hasFlag(flags, FLAG_1)) {
            saved_peer_id.serializeToStream(stream);
        }
        reactions.serializeToStream(stream);
    }
}
