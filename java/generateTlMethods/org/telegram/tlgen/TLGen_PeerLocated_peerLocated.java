// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

public final class TLGen_PeerLocated_peerLocated extends TLGen_PeerLocated {
    public static final int constructor = 0xca461b5d;

    public TLGen_Peer peer;
    public int expires;
    public int distance;

    @Override
    public String getName() {
        return "peerLocated";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        peer = TLGen_Peer.TLdeserialize(stream, stream.readInt32(exception), exception);
        expires = stream.readInt32(exception);
        distance = stream.readInt32(exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        peer.serializeToStream(stream);
        stream.writeInt32(expires);
        stream.writeInt32(distance);
    }
}
