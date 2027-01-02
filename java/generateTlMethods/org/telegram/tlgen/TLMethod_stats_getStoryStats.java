// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;

public final class TLMethod_stats_getStoryStats extends TLMethod<TLGen_stats_StoryStats> {
    public static final int constructor = 0x374fef40;

    private int flags;
    public boolean dark;
    public TLGen_InputPeer peer;
    public int id;

    @Override
    public String getName() {
        return "stats.getStoryStats";
    }

    @Override
    public TLGen_stats_StoryStats deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLGen_stats_StoryStats.TLdeserialize(stream, constructor, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_0, dark);
        stream.writeInt32(flags);
        peer.serializeToStream(stream);
        stream.writeInt32(id);
    }
}
