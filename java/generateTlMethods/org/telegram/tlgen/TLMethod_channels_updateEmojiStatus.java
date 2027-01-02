// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;

public final class TLMethod_channels_updateEmojiStatus extends TLMethod<TLGen_Updates> {
    public static final int constructor = 0xf0d3e6a8;

    public TLGen_InputChannel channel;
    public TLRPC.EmojiStatus emoji_status;

    @Override
    public String getName() {
        return "channels.updateEmojiStatus";
    }

    @Override
    public TLGen_Updates deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLGen_Updates.TLdeserialize(stream, constructor, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        channel.serializeToStream(stream);
        emoji_status.serializeToStream(stream);
    }
}
