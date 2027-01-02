// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;

public final class TLMethod_channels_getFullChannel extends TLMethod<TLGen_messages_ChatFull> {
    public static final int constructor = 0x8736a09;

    public TLGen_InputChannel channel;

    @Override
    public String getName() {
        return "channels.getFullChannel";
    }

    @Override
    public TLGen_messages_ChatFull deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLGen_messages_ChatFull.TLdeserialize(stream, constructor, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        channel.serializeToStream(stream);
    }
}
