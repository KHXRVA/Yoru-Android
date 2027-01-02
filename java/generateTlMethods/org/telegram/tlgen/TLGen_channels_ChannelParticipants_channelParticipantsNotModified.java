// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.OutputSerializedData;

public final class TLGen_channels_ChannelParticipants_channelParticipantsNotModified extends TLGen_channels_ChannelParticipants {
    public static final int constructor = 0xf0173fe9;

    @Override
    public String getName() {
        return "channels.channelParticipantsNotModified";
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
    }
}
