// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;

public final class TLMethod_channels_getInactiveChannels extends TLMethod<TLGen_messages_InactiveChats> {
    public static final int constructor = 0x11e831ee;

    @Override
    public String getName() {
        return "channels.getInactiveChannels";
    }

    @Override
    public TLGen_messages_InactiveChats deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLGen_messages_InactiveChats.TLdeserialize(stream, constructor, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
    }
}
