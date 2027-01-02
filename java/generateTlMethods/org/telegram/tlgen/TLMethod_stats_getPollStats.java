// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;

public final class TLMethod_stats_getPollStats extends TLMethod<TLGen_stats_PollStats> {
    public static final int constructor = 0xc27dfa68;

    private int flags;
    public boolean dark;
    public TLGen_InputPeer peer;
    public int msg_id;

    @Override
    public String getName() {
        return "stats.getPollStats";
    }

    @Override
    public TLGen_stats_PollStats deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLGen_stats_PollStats.TLdeserialize(stream, constructor, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_0, dark);
        stream.writeInt32(flags);
        peer.serializeToStream(stream);
        stream.writeInt32(msg_id);
    }
}
