// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

public final class TLGen_ChannelParticipantsFilter_channelParticipantsMentions extends TLGen_ChannelParticipantsFilter {
    public static final int constructor = 0xe04b5ceb;

    public int flags;
    public int top_msg_id;

    @Override
    public String getName() {
        return "channelParticipantsMentions";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        flags = stream.readInt32(exception);
        if (hasFlag(flags, FLAG_0)) {
            q = stream.readString(exception);
        }
        if (hasFlag(flags, FLAG_1)) {
            top_msg_id = stream.readInt32(exception);
        }
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeInt32(flags);
        if (hasFlag(flags, FLAG_0)) {
            stream.writeString(q);
        }
        if (hasFlag(flags, FLAG_1)) {
            stream.writeInt32(top_msg_id);
        }
    }
}
