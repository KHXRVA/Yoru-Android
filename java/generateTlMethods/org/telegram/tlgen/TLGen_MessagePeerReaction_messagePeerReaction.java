// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLRPC;

public class TLGen_MessagePeerReaction_messagePeerReaction extends TLGen_MessagePeerReaction {
    public static final int constructor = 0x8c79b63c;

    @Override
    public String getName() {
        return "messagePeerReaction";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        flags = stream.readInt32(exception);
        big = hasFlag(flags, FLAG_0);
        unread = hasFlag(flags, FLAG_1);
        my = hasFlag(flags, FLAG_2);
        peer_id = TLGen_Peer.TLdeserialize(stream, stream.readInt32(exception), exception);
        date = stream.readInt32(exception);
        reaction = TLRPC.Reaction.TLdeserialize(stream, stream.readInt32(exception), exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_0, big);
        flags = setFlag(flags, FLAG_1, unread);
        flags = setFlag(flags, FLAG_2, my);
        stream.writeInt32(flags);
        peer_id.serializeToStream(stream);
        stream.writeInt32(date);
        reaction.serializeToStream(stream);
    }
}
