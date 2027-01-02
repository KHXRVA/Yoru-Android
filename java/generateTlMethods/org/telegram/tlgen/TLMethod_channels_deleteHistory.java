// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;

public final class TLMethod_channels_deleteHistory extends TLMethod<TLGen_Updates> {
    public static final int constructor = 0x9baa9647;

    private int flags;
    public boolean for_everyone;
    public TLGen_InputChannel channel;
    public int max_id;

    @Override
    public String getName() {
        return "channels.deleteHistory";
    }

    @Override
    public TLGen_Updates deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLGen_Updates.TLdeserialize(stream, constructor, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_0, for_everyone);
        stream.writeInt32(flags);
        channel.serializeToStream(stream);
        stream.writeInt32(max_id);
    }
}
