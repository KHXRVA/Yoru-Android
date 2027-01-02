// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;

public final class TLMethod_phone_getGroupCallStreamRtmpUrl extends TLMethod<TLGen_phone_GroupCallStreamRtmpUrl> {
    public static final int constructor = 0x5af4c73a;

    private int flags;
    public boolean live_story;
    public TLGen_InputPeer peer;
    public boolean revoke;

    @Override
    public String getName() {
        return "phone.getGroupCallStreamRtmpUrl";
    }

    @Override
    public TLGen_phone_GroupCallStreamRtmpUrl deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLGen_phone_GroupCallStreamRtmpUrl.TLdeserialize(stream, constructor, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_0, live_story);
        stream.writeInt32(flags);
        peer.serializeToStream(stream);
        stream.writeBool(revoke);
    }
}
