// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;

public final class TLMethod_channels_toggleJoinRequest extends TLMethod<TLGen_Updates> {
    public static final int constructor = 0xecc2618;

    private int flags;
    public boolean apply_to_invites;
    public TLGen_InputChannel channel;
    public boolean enabled;
    public TLGen_InputUser guard_bot;

    @Override
    public String getName() {
        return "channels.toggleJoinRequest";
    }

    @Override
    public TLGen_Updates deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLGen_Updates.TLdeserialize(stream, constructor, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_1, apply_to_invites);
        flags = setFlag(flags, FLAG_0, guard_bot != null);
        stream.writeInt32(flags);
        channel.serializeToStream(stream);
        stream.writeBool(enabled);
        if (hasFlag(flags, FLAG_0)) {
            guard_bot.serializeToStream(stream);
        }
    }
}
