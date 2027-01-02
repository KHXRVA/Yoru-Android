// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;

public final class TLMethod_channels_updatePaidMessagesPrice extends TLMethod<TLGen_Updates> {
    public static final int constructor = 0x4b12327b;

    private int flags;
    public boolean broadcast_messages_allowed;
    public TLGen_InputChannel channel;
    public long send_paid_messages_stars;

    @Override
    public String getName() {
        return "channels.updatePaidMessagesPrice";
    }

    @Override
    public TLGen_Updates deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLGen_Updates.TLdeserialize(stream, constructor, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_0, broadcast_messages_allowed);
        stream.writeInt32(flags);
        channel.serializeToStream(stream);
        stream.writeInt64(send_paid_messages_stars);
    }
}
