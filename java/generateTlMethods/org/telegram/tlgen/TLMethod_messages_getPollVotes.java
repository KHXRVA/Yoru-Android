// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;

public final class TLMethod_messages_getPollVotes extends TLMethod<TLGen_messages_VotesList> {
    public static final int constructor = 0xb86e380e;

    private int flags;
    public TLGen_InputPeer peer;
    public int id;
    public byte[] option;
    public String offset;
    public int limit;

    @Override
    public String getName() {
        return "messages.getPollVotes";
    }

    @Override
    public TLGen_messages_VotesList deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLGen_messages_VotesList.TLdeserialize(stream, constructor, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_0, option != null);
        flags = setFlag(flags, FLAG_1, offset != null);
        stream.writeInt32(flags);
        peer.serializeToStream(stream);
        stream.writeInt32(id);
        if (hasFlag(flags, FLAG_0)) {
            stream.writeByteArray(option);
        }
        if (hasFlag(flags, FLAG_1)) {
            stream.writeString(offset);
        }
        stream.writeInt32(limit);
    }
}
