// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;

public final class TLMethod_stats_getMessagePublicForwards extends TLMethod<TLGen_stats_PublicForwards> {
    public static final int constructor = 0x5f150144;

    public TLGen_InputChannel channel;
    public int msg_id;
    public String offset;
    public int limit;

    @Override
    public String getName() {
        return "stats.getMessagePublicForwards";
    }

    @Override
    public TLGen_stats_PublicForwards deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLGen_stats_PublicForwards.TLdeserialize(stream, constructor, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        channel.serializeToStream(stream);
        stream.writeInt32(msg_id);
        stream.writeString(offset);
        stream.writeInt32(limit);
    }
}
