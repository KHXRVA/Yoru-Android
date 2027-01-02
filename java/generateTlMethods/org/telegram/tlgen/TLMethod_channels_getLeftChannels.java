// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;

public final class TLMethod_channels_getLeftChannels extends TLMethod<TLGen_messages_Chats> {
    public static final int constructor = 0x8341ecc0;

    public int offset;

    @Override
    public String getName() {
        return "channels.getLeftChannels";
    }

    @Override
    public TLGen_messages_Chats deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLGen_messages_Chats.TLdeserialize(stream, constructor, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeInt32(offset);
    }
}
