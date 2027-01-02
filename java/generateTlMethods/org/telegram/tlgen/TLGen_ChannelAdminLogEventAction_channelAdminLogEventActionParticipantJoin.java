// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.OutputSerializedData;

public final class TLGen_ChannelAdminLogEventAction_channelAdminLogEventActionParticipantJoin extends TLGen_ChannelAdminLogEventAction {
    public static final int constructor = 0x183040d3;

    @Override
    public String getName() {
        return "channelAdminLogEventActionParticipantJoin";
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
    }
}
