// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;

public final class TLMethod_channels_editPhoto extends TLMethod<TLGen_Updates> {
    public static final int constructor = 0xf12e57c9;

    public TLGen_InputChannel channel;
    public TLGen_InputChatPhoto photo;

    @Override
    public String getName() {
        return "channels.editPhoto";
    }

    @Override
    public TLGen_Updates deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLGen_Updates.TLdeserialize(stream, constructor, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        channel.serializeToStream(stream);
        photo.serializeToStream(stream);
    }
}
