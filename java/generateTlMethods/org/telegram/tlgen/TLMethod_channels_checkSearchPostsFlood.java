// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;

public final class TLMethod_channels_checkSearchPostsFlood extends TLMethod<TLGen_SearchPostsFlood> {
    public static final int constructor = 0x22567115;

    private int flags;
    public String query;

    @Override
    public String getName() {
        return "channels.checkSearchPostsFlood";
    }

    @Override
    public TLGen_SearchPostsFlood deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLGen_SearchPostsFlood.TLdeserialize(stream, constructor, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_0, query != null);
        stream.writeInt32(flags);
        if (hasFlag(flags, FLAG_0)) {
            stream.writeString(query);
        }
    }
}
