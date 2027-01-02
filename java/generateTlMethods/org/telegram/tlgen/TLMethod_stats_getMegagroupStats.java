// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;

public final class TLMethod_stats_getMegagroupStats extends TLMethod<TLGen_stats_MegagroupStats> {
    public static final int constructor = 0xdcdf8607;

    private int flags;
    public boolean dark;
    public TLGen_InputChannel channel;

    @Override
    public String getName() {
        return "stats.getMegagroupStats";
    }

    @Override
    public TLGen_stats_MegagroupStats deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLGen_stats_MegagroupStats.TLdeserialize(stream, constructor, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_0, dark);
        stream.writeInt32(flags);
        channel.serializeToStream(stream);
    }
}
