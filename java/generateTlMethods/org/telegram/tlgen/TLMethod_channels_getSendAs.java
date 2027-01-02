// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;

public final class TLMethod_channels_getSendAs extends TLMethod<TLGen_channels_SendAsPeers> {
    public static final int constructor = 0xe785a43f;

    private int flags;
    public boolean for_paid_reactions;
    public boolean for_live_stories;
    public TLGen_InputPeer peer;

    @Override
    public String getName() {
        return "channels.getSendAs";
    }

    @Override
    public TLGen_channels_SendAsPeers deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLGen_channels_SendAsPeers.TLdeserialize(stream, constructor, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_0, for_paid_reactions);
        flags = setFlag(flags, FLAG_1, for_live_stories);
        stream.writeInt32(flags);
        peer.serializeToStream(stream);
    }
}
