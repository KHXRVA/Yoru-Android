// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.Vector;

import java.util.ArrayList;

public final class TLGen_MessagePeerVote_messagePeerVoteMultiple extends TLGen_MessagePeerVote {
    public static final int constructor = 0x4628f6e6;

    public ArrayList<byte[]> options = new ArrayList<>();

    @Override
    public String getName() {
        return "messagePeerVoteMultiple";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        peer = TLGen_Peer.TLdeserialize(stream, stream.readInt32(exception), exception);
        options = Vector.deserializeByteArray(stream, exception);
        date = stream.readInt32(exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        peer.serializeToStream(stream);
        Vector.serializeByteArray(stream, options);
        stream.writeInt32(date);
    }
}
