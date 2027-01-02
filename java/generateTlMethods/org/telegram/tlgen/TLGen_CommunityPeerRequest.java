// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

public final class TLGen_CommunityPeerRequest extends TLObject {
    public static final int constructor = 0x7beafa85;

    private int flags;
    public boolean visible;
    public TLGen_Peer peer;
    public long requested_by;
    public int date;

    public static TLGen_CommunityPeerRequest TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        final TLGen_CommunityPeerRequest result = TLGen_CommunityPeerRequest.constructor != constructor ? null : new TLGen_CommunityPeerRequest();
        return TLdeserialize("communityPeerRequest", result, stream, constructor, exception);
    }

    @Override
    public String getName() {
        return "communityPeerRequest";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        flags = stream.readInt32(exception);
        visible = hasFlag(flags, FLAG_0);
        peer = TLGen_Peer.TLdeserialize(stream, stream.readInt32(exception), exception);
        requested_by = stream.readInt64(exception);
        date = stream.readInt32(exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_0, visible);
        stream.writeInt32(flags);
        peer.serializeToStream(stream);
        stream.writeInt64(requested_by);
        stream.writeInt32(date);
    }
}
