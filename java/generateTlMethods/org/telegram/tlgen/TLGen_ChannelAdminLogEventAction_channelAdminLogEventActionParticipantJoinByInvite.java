// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

public final class TLGen_ChannelAdminLogEventAction_channelAdminLogEventActionParticipantJoinByInvite extends TLGen_ChannelAdminLogEventAction {
    public static final int constructor = 0xfe9fc158;

    private int flags;
    public boolean via_chatlist;
    public TLGen_ExportedChatInvite invite;

    @Override
    public String getName() {
        return "channelAdminLogEventActionParticipantJoinByInvite";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        flags = stream.readInt32(exception);
        via_chatlist = hasFlag(flags, FLAG_0);
        invite = TLGen_ExportedChatInvite.TLdeserialize(stream, stream.readInt32(exception), exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_0, via_chatlist);
        stream.writeInt32(flags);
        invite.serializeToStream(stream);
    }
}
