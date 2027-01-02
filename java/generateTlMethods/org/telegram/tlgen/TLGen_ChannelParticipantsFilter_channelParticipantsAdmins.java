// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.OutputSerializedData;

public final class TLGen_ChannelParticipantsFilter_channelParticipantsAdmins extends TLGen_ChannelParticipantsFilter {
    public static final int constructor = 0xb4608969;

    @Override
    public String getName() {
        return "channelParticipantsAdmins";
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
    }
}
