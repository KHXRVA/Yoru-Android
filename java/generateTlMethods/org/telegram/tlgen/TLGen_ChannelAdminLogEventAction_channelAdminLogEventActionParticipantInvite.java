// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLRPC;

public final class TLGen_ChannelAdminLogEventAction_channelAdminLogEventActionParticipantInvite extends TLGen_ChannelAdminLogEventAction {
    public static final int constructor = 0xe31c34d8;

    public TLRPC.ChannelParticipant participant;

    @Override
    public String getName() {
        return "channelAdminLogEventActionParticipantInvite";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        participant = TLRPC.ChannelParticipant.TLdeserialize(stream, stream.readInt32(exception), exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        participant.serializeToStream(stream);
    }
}
