// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

public final class TLGen_PeerBlocked extends TLObject {
    public static final int constructor = 0xe8fd8014;

    public TLGen_Peer peer_id;
    public int date;

    public static TLGen_PeerBlocked TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        final TLGen_PeerBlocked result = TLGen_PeerBlocked.constructor != constructor ? null : new TLGen_PeerBlocked();
        return TLdeserialize("peerBlocked", result, stream, constructor, exception);
    }

    @Override
    public String getName() {
        return "peerBlocked";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        peer_id = TLGen_Peer.TLdeserialize(stream, stream.readInt32(exception), exception);
        date = stream.readInt32(exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        peer_id.serializeToStream(stream);
        stream.writeInt32(date);
    }
}
