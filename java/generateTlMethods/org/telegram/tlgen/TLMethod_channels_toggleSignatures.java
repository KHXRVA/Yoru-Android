// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;

public final class TLMethod_channels_toggleSignatures extends TLMethod<TLGen_Updates> {
    public static final int constructor = 0x418d549c;

    private int flags;
    public boolean signatures_enabled;
    public boolean profiles_enabled;
    public TLGen_InputChannel channel;

    @Override
    public String getName() {
        return "channels.toggleSignatures";
    }

    @Override
    public TLGen_Updates deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLGen_Updates.TLdeserialize(stream, constructor, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_0, signatures_enabled);
        flags = setFlag(flags, FLAG_1, profiles_enabled);
        stream.writeInt32(flags);
        channel.serializeToStream(stream);
    }
}
