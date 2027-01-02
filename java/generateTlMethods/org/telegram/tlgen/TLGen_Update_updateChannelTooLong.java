// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLRPC;

public final class TLGen_Update_updateChannelTooLong extends TLGen_Update {
    public static final int constructor = 0x54dec275;

    private int flags;
    public long channel_id;
    public int pts;
    public int last_msg_id;
    public int last_msg_date;
    public TLRPC.Message last_message;
    public int read_inbox_max_id;
    public int read_outbox_max_id;

    @Override
    public String getName() {
        return "updateChannelTooLong";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        flags = stream.readInt32(exception);
        channel_id = stream.readInt64(exception);
        if (hasFlag(flags, FLAG_0)) {
            pts = stream.readInt32(exception);
        }
        if (hasFlag(flags, FLAG_1)) {
            last_msg_id = stream.readInt32(exception);
            last_msg_date = stream.readInt32(exception);
        }
        if (hasFlag(flags, FLAG_2)) {
            last_message = TLRPC.Message.TLdeserialize(stream, stream.readInt32(exception), exception);
        }
        if (hasFlag(flags, FLAG_3)) {
            read_inbox_max_id = stream.readInt32(exception);
            read_outbox_max_id = stream.readInt32(exception);
        }
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_2, last_message != null);
        stream.writeInt32(flags);
        stream.writeInt64(channel_id);
        if (hasFlag(flags, FLAG_0)) {
            stream.writeInt32(pts);
        }
        if (hasFlag(flags, FLAG_1)) {
            stream.writeInt32(last_msg_id);
            stream.writeInt32(last_msg_date);
        }
        if (hasFlag(flags, FLAG_2)) {
            last_message.serializeToStream(stream);
        }
        if (hasFlag(flags, FLAG_3)) {
            stream.writeInt32(read_inbox_max_id);
            stream.writeInt32(read_outbox_max_id);
        }
    }
}
