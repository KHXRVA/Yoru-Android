// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

public final class TLGen_ChannelAdminLogEventAction_channelAdminLogEventActionParticipantUnmute extends TLGen_ChannelAdminLogEventAction {
    public static final int constructor = 0xe64429c0;

    public TLGen_GroupCallParticipant participant;

    @Override
    public String getName() {
        return "channelAdminLogEventActionParticipantUnmute";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        participant = TLGen_GroupCallParticipant.TLdeserialize(stream, stream.readInt32(exception), exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        participant.serializeToStream(stream);
    }
}
