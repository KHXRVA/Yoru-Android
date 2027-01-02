// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

public final class TLGen_MessagePeerVote_messagePeerVote extends TLGen_MessagePeerVote {
    public static final int constructor = 0xb6cc2d5c;

    public byte[] option;

    @Override
    public String getName() {
        return "messagePeerVote";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        peer = TLGen_Peer.TLdeserialize(stream, stream.readInt32(exception), exception);
        option = stream.readByteArray(exception);
        date = stream.readInt32(exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        peer.serializeToStream(stream);
        stream.writeByteArray(option);
        stream.writeInt32(date);
    }
}
