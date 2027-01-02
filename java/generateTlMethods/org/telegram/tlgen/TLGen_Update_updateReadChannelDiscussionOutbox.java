// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

public final class TLGen_Update_updateReadChannelDiscussionOutbox extends TLGen_Update {
    public static final int constructor = 0x695c9e7c;

    public long channel_id;
    public int top_msg_id;
    public int read_max_id;

    @Override
    public String getName() {
        return "updateReadChannelDiscussionOutbox";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        channel_id = stream.readInt64(exception);
        top_msg_id = stream.readInt32(exception);
        read_max_id = stream.readInt32(exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeInt64(channel_id);
        stream.writeInt32(top_msg_id);
        stream.writeInt32(read_max_id);
    }
}
