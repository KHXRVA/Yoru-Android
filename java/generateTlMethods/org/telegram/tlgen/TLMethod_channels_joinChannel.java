// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;

public final class TLMethod_channels_joinChannel extends TLMethod<TLGen_messages_ChatInviteJoinResult> {
    public static final int constructor = 0x416cb50c;

    private int flags;
    public boolean for_news;
    public TLGen_InputChannel channel;

    @Override
    public String getName() {
        return "channels.joinChannel";
    }

    @Override
    public TLGen_messages_ChatInviteJoinResult deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLGen_messages_ChatInviteJoinResult.TLdeserialize(stream, constructor, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_0, for_news);
        stream.writeInt32(flags);
        channel.serializeToStream(stream);
    }
}
