// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;

public final class TLMethod_messages_getUnreadPollVotes extends TLMethod<TLGen_messages_Messages> {
    public static final int constructor = 0x43286cf2;

    private int flags;
    public TLGen_InputPeer peer;
    public int top_msg_id;
    public int offset_id;
    public int add_offset;
    public int limit;
    public int max_id;
    public int min_id;

    @Override
    public String getName() {
        return "messages.getUnreadPollVotes";
    }

    @Override
    public TLGen_messages_Messages deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLGen_messages_Messages.TLdeserialize(stream, constructor, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeInt32(flags);
        peer.serializeToStream(stream);
        if (hasFlag(flags, FLAG_0)) {
            stream.writeInt32(top_msg_id);
        }
        stream.writeInt32(offset_id);
        stream.writeInt32(add_offset);
        stream.writeInt32(limit);
        stream.writeInt32(max_id);
        stream.writeInt32(min_id);
    }
}
