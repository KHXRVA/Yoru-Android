// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

public final class TLGen_Update_updateMonoForumNoPaidException extends TLGen_Update {
    public static final int constructor = 0x9f812b08;

    private int flags;
    public boolean exception;
    public long channel_id;
    public TLGen_Peer saved_peer_id;

    @Override
    public String getName() {
        return "updateMonoForumNoPaidException";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        flags = stream.readInt32(exception);
        this.exception = hasFlag(flags, FLAG_0);
        channel_id = stream.readInt64(exception);
        saved_peer_id = TLGen_Peer.TLdeserialize(stream, stream.readInt32(exception), exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_0, exception);
        stream.writeInt32(flags);
        stream.writeInt64(channel_id);
        saved_peer_id.serializeToStream(stream);
    }
}
