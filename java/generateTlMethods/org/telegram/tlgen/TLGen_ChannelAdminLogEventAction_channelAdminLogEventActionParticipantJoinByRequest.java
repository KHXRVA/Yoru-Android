// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

public final class TLGen_ChannelAdminLogEventAction_channelAdminLogEventActionParticipantJoinByRequest extends TLGen_ChannelAdminLogEventAction {
    public static final int constructor = 0xafb6144a;

    public TLGen_ExportedChatInvite invite;
    public long approved_by;

    @Override
    public String getName() {
        return "channelAdminLogEventActionParticipantJoinByRequest";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        invite = TLGen_ExportedChatInvite.TLdeserialize(stream, stream.readInt32(exception), exception);
        approved_by = stream.readInt64(exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        invite.serializeToStream(stream);
        stream.writeInt64(approved_by);
    }
}
