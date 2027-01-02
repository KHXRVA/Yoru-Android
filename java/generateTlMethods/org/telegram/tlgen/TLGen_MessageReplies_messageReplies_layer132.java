// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.Vector;

final class TLGen_MessageReplies_messageReplies_layer132 extends TLGen_MessageReplies_messageReplies {
    public static final int constructor = 0x4128faac;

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
            channel_id = stream.readInt32(exception);
        }
        if (hasFlag(flags, FLAG_2)) {
            max_id = stream.readInt32(exception);
        }
        if (hasFlag(flags, FLAG_3)) {
            read_max_id = stream.readInt32(exception);
        }
    }
}
