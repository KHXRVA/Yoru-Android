// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLRPC;

public final class TLGen_ChannelAdminLogEventAction_channelAdminLogEventActionParticipantToggleAdmin extends TLGen_ChannelAdminLogEventAction {
    public static final int constructor = 0xd5676710;

    public TLRPC.ChannelParticipant prev_participant;
    public TLRPC.ChannelParticipant new_participant;

    @Override
    public String getName() {
        return "channelAdminLogEventActionParticipantToggleAdmin";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        prev_participant = TLRPC.ChannelParticipant.TLdeserialize(stream, stream.readInt32(exception), exception);
        new_participant = TLRPC.ChannelParticipant.TLdeserialize(stream, stream.readInt32(exception), exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        prev_participant.serializeToStream(stream);
        new_participant.serializeToStream(stream);
    }
}
