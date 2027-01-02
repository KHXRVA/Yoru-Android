// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.OutputSerializedData;

public final class TLGen_ChannelParticipantsFilter_channelParticipantsRecent extends TLGen_ChannelParticipantsFilter {
    public static final int constructor = 0xde3f3c79;

    @Override
    public String getName() {
        return "channelParticipantsRecent";
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
    }
}
