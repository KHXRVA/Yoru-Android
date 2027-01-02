// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;

public final class TLMethod_channels_getChannelRecommendations extends TLMethod<TLGen_messages_Chats> {
    public static final int constructor = 0x25a71742;

    private int flags;
    public TLGen_InputChannel channel;

    @Override
    public String getName() {
        return "channels.getChannelRecommendations";
    }

    @Override
    public TLGen_messages_Chats deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLGen_messages_Chats.TLdeserialize(stream, constructor, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_0, channel != null);
        stream.writeInt32(flags);
        if (hasFlag(flags, FLAG_0)) {
            channel.serializeToStream(stream);
        }
    }
}
