// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

public final class TLGen_Update_updateMessagePoll extends TLGen_Update {
    public static final int constructor = 0xd64c522b;

    private int flags;
    public TLGen_Peer peer;
    public int msg_id;
    public int top_msg_id;
    public long poll_id;
    public TLGen_Poll poll;
    public TLGen_PollResults results;

    @Override
    public String getName() {
        return "updateMessagePoll";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        flags = stream.readInt32(exception);
        if (hasFlag(flags, FLAG_1)) {
            peer = TLGen_Peer.TLdeserialize(stream, stream.readInt32(exception), exception);
            msg_id = stream.readInt32(exception);
        }
        if (hasFlag(flags, FLAG_2)) {
            top_msg_id = stream.readInt32(exception);
        }
        poll_id = stream.readInt64(exception);
        if (hasFlag(flags, FLAG_0)) {
            poll = TLGen_Poll.TLdeserialize(stream, stream.readInt32(exception), exception);
        }
        results = TLGen_PollResults.TLdeserialize(stream, stream.readInt32(exception), exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_0, poll != null);
        stream.writeInt32(flags);
        if (hasFlag(flags, FLAG_1)) {
            peer.serializeToStream(stream);
            stream.writeInt32(msg_id);
        }
        if (hasFlag(flags, FLAG_2)) {
            stream.writeInt32(top_msg_id);
        }
        stream.writeInt64(poll_id);
        if (hasFlag(flags, FLAG_0)) {
            poll.serializeToStream(stream);
        }
        results.serializeToStream(stream);
    }
}
