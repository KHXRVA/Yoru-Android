// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

public final class TLGen_ChannelAdminLogEventAction_channelAdminLogEventActionParticipantEditRank extends TLGen_ChannelAdminLogEventAction {
    public static final int constructor = 0x5806b4ec;

    public long user_id;
    public String prev_rank;
    public String new_rank;

    @Override
    public String getName() {
        return "channelAdminLogEventActionParticipantEditRank";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        user_id = stream.readInt64(exception);
        prev_rank = stream.readString(exception);
        new_rank = stream.readString(exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeInt64(user_id);
        stream.writeString(prev_rank);
        stream.writeString(new_rank);
    }
}
