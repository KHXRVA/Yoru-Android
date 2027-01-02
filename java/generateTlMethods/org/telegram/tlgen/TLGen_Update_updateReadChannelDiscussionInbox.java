// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

public final class TLGen_Update_updateReadChannelDiscussionInbox extends TLGen_Update {
    public static final int constructor = 0xd6b19546;

    private int flags;
    public long channel_id;
    public int top_msg_id;
    public int read_max_id;
    public long broadcast_id;
    public int broadcast_post;

    @Override
    public String getName() {
        return "updateReadChannelDiscussionInbox";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        flags = stream.readInt32(exception);
        channel_id = stream.readInt64(exception);
        top_msg_id = stream.readInt32(exception);
        read_max_id = stream.readInt32(exception);
        if (hasFlag(flags, FLAG_0)) {
            broadcast_id = stream.readInt64(exception);
            broadcast_post = stream.readInt32(exception);
        }
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeInt32(flags);
        stream.writeInt64(channel_id);
        stream.writeInt32(top_msg_id);
        stream.writeInt32(read_max_id);
        if (hasFlag(flags, FLAG_0)) {
            stream.writeInt64(broadcast_id);
            stream.writeInt32(broadcast_post);
        }
    }
}
