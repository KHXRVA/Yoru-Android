// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.Vector;

public class TLGen_MessageReplies_messageReplies extends TLGen_MessageReplies {
    public static final int constructor = 0x83d60fc2;

    @Override
    public String getName() {
        return "messageReplies";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        flags = stream.readInt32(exception);
        comments = hasFlag(flags, FLAG_0);
        replies = stream.readInt32(exception);
        replies_pts = stream.readInt32(exception);
        if (hasFlag(flags, FLAG_1)) {
            recent_repliers = Vector.deserialize(stream, TLGen_Peer::TLdeserialize, exception);
        }
        if (hasFlag(flags, FLAG_0)) {
            channel_id = stream.readInt64(exception);
        }
        if (hasFlag(flags, FLAG_2)) {
            max_id = stream.readInt32(exception);
        }
        if (hasFlag(flags, FLAG_3)) {
            read_max_id = stream.readInt32(exception);
        }
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_0, comments);
        stream.writeInt32(flags);
        stream.writeInt32(replies);
        stream.writeInt32(replies_pts);
        if (hasFlag(flags, FLAG_1)) {
            Vector.serialize(stream, recent_repliers);
        }
        if (hasFlag(flags, FLAG_0)) {
            stream.writeInt64(channel_id);
        }
        if (hasFlag(flags, FLAG_2)) {
            stream.writeInt32(max_id);
        }
        if (hasFlag(flags, FLAG_3)) {
            stream.writeInt32(read_max_id);
        }
    }
}
