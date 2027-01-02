// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

public final class TLGen_Update_updateReadMonoForumInbox extends TLGen_Update {
    public static final int constructor = 0x77b0e372;

    public long channel_id;
    public TLGen_Peer saved_peer_id;
    public int read_max_id;

    @Override
    public String getName() {
        return "updateReadMonoForumInbox";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        channel_id = stream.readInt64(exception);
        saved_peer_id = TLGen_Peer.TLdeserialize(stream, stream.readInt32(exception), exception);
        read_max_id = stream.readInt32(exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeInt64(channel_id);
        saved_peer_id.serializeToStream(stream);
        stream.writeInt32(read_max_id);
    }
}
