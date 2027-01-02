// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;

public final class TLMethod_channels_updateColor extends TLMethod<TLGen_Updates> {
    public static final int constructor = 0xd8aa3671;

    public int flags;
    public boolean for_profile;
    public TLGen_InputChannel channel;
    public int color;
    public long background_emoji_id;

    @Override
    public String getName() {
        return "channels.updateColor";
    }

    @Override
    public TLGen_Updates deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLGen_Updates.TLdeserialize(stream, constructor, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_1, for_profile);
        stream.writeInt32(flags);
        channel.serializeToStream(stream);
        if (hasFlag(flags, FLAG_2)) {
            stream.writeInt32(color);
        }
        if (hasFlag(flags, FLAG_0)) {
            stream.writeInt64(background_emoji_id);
        }
    }
}
