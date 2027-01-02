// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;

public final class TLMethod_channels_getParticipant extends TLMethod<TLGen_channels_ChannelParticipant> {
    public static final int constructor = 0xa0ab6cc6;

    public TLGen_InputChannel channel;
    public TLGen_InputPeer participant;

    @Override
    public String getName() {
        return "channels.getParticipant";
    }

    @Override
    public TLGen_channels_ChannelParticipant deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLGen_channels_ChannelParticipant.TLdeserialize(stream, constructor, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        channel.serializeToStream(stream);
        participant.serializeToStream(stream);
    }
}
