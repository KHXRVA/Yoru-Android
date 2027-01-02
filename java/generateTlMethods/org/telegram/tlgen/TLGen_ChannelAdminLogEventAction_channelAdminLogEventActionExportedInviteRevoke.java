// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

public final class TLGen_ChannelAdminLogEventAction_channelAdminLogEventActionExportedInviteRevoke extends TLGen_ChannelAdminLogEventAction {
    public static final int constructor = 0x410a134e;

    public TLGen_ExportedChatInvite invite;

    @Override
    public String getName() {
        return "channelAdminLogEventActionExportedInviteRevoke";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        invite = TLGen_ExportedChatInvite.TLdeserialize(stream, stream.readInt32(exception), exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        invite.serializeToStream(stream);
    }
}
