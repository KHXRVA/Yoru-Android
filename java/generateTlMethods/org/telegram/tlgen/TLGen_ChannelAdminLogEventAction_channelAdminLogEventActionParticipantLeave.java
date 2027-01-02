// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.OutputSerializedData;

public final class TLGen_ChannelAdminLogEventAction_channelAdminLogEventActionParticipantLeave extends TLGen_ChannelAdminLogEventAction {
    public static final int constructor = 0xf89777f2;

    @Override
    public String getName() {
        return "channelAdminLogEventActionParticipantLeave";
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
    }
}
