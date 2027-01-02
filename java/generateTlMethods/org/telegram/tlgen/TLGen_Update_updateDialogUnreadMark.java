// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

public final class TLGen_Update_updateDialogUnreadMark extends TLGen_Update {
    public static final int constructor = 0xb658f23e;

    private int flags;
    public boolean unread;
    public TLGen_DialogPeer peer;
    public TLGen_Peer saved_peer_id;

    @Override
    public String getName() {
        return "updateDialogUnreadMark";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        flags = stream.readInt32(exception);
        unread = hasFlag(flags, FLAG_0);
        peer = TLGen_DialogPeer.TLdeserialize(stream, stream.readInt32(exception), exception);
        if (hasFlag(flags, FLAG_1)) {
            saved_peer_id = TLGen_Peer.TLdeserialize(stream, stream.readInt32(exception), exception);
        }
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_0, unread);
        flags = setFlag(flags, FLAG_1, saved_peer_id != null);
        stream.writeInt32(flags);
        peer.serializeToStream(stream);
        if (hasFlag(flags, FLAG_1)) {
            saved_peer_id.serializeToStream(stream);
        }
    }
}
