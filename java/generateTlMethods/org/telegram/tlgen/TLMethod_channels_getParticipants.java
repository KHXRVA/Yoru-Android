// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;

public final class TLMethod_channels_getParticipants extends TLMethod<TLGen_channels_ChannelParticipants> {
    public static final int constructor = 0x77ced9d0;

    public TLGen_InputChannel channel;
    public TLGen_ChannelParticipantsFilter filter;
    public int offset;
    public int limit;
    public long hash;

    @Override
    public String getName() {
        return "channels.getParticipants";
    }

    @Override
    public TLGen_channels_ChannelParticipants deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLGen_channels_ChannelParticipants.TLdeserialize(stream, constructor, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        channel.serializeToStream(stream);
        filter.serializeToStream(stream);
        stream.writeInt32(offset);
        stream.writeInt32(limit);
        stream.writeInt64(hash);
    }
}
