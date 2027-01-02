// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.OutputSerializedData;

public final class TLGen_ChannelParticipantsFilter_channelParticipantsBots extends TLGen_ChannelParticipantsFilter {
    public static final int constructor = 0xb0d1865b;

    @Override
    public String getName() {
        return "channelParticipantsBots";
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
    }
}
