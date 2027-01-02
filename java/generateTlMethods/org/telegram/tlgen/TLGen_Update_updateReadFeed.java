// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

public final class TLGen_Update_updateReadFeed extends TLGen_Update {
    public static final int constructor = 0x74585fb1;

    private int flags;
    public int filter_id;
    public TLGen_FeedPosition max_position;
    public int unread_count;
    public int unread_muted_count;

    @Override
    public String getName() {
        return "updateReadFeed";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        flags = stream.readInt32(exception);
        filter_id = stream.readInt32(exception);
        max_position = TLGen_FeedPosition.TLdeserialize(stream, stream.readInt32(exception), exception);
        if (hasFlag(flags, FLAG_0)) {
            unread_count = stream.readInt32(exception);
            unread_muted_count = stream.readInt32(exception);
        }
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeInt32(flags);
        stream.writeInt32(filter_id);
        max_position.serializeToStream(stream);
        if (hasFlag(flags, FLAG_0)) {
            stream.writeInt32(unread_count);
            stream.writeInt32(unread_muted_count);
        }
    }
}
