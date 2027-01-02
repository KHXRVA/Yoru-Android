// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

public final class TLGen_Update_updateReadChannelInbox extends TLGen_Update {
    public static final int constructor = 0x922e6e10;

    private int flags;
    public int folder_id;
    public long channel_id;
    public int max_id;
    public int still_unread_count;
    public int pts;

    @Override
    public String getName() {
        return "updateReadChannelInbox";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        flags = stream.readInt32(exception);
        if (hasFlag(flags, FLAG_0)) {
            folder_id = stream.readInt32(exception);
        }
        channel_id = stream.readInt64(exception);
        max_id = stream.readInt32(exception);
        still_unread_count = stream.readInt32(exception);
        pts = stream.readInt32(exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeInt32(flags);
        if (hasFlag(flags, FLAG_0)) {
            stream.writeInt32(folder_id);
        }
        stream.writeInt64(channel_id);
        stream.writeInt32(max_id);
        stream.writeInt32(still_unread_count);
        stream.writeInt32(pts);
    }
}
