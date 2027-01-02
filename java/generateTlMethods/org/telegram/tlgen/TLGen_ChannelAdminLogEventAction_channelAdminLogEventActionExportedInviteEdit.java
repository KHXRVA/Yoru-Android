// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

public final class TLGen_ChannelAdminLogEventAction_channelAdminLogEventActionExportedInviteEdit extends TLGen_ChannelAdminLogEventAction {
    public static final int constructor = 0xe90ebb59;

    public TLGen_ExportedChatInvite prev_invite;
    public TLGen_ExportedChatInvite new_invite;

    @Override
    public String getName() {
        return "channelAdminLogEventActionExportedInviteEdit";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        prev_invite = TLGen_ExportedChatInvite.TLdeserialize(stream, stream.readInt32(exception), exception);
        new_invite = TLGen_ExportedChatInvite.TLdeserialize(stream, stream.readInt32(exception), exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        prev_invite.serializeToStream(stream);
        new_invite.serializeToStream(stream);
    }
}
