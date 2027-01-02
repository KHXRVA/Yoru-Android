// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

public final class TLGen_CommunityPeer extends TLObject {
    public static final int constructor = 0x76141ebd;

    public int flags;
    public boolean can_view_history;
    public boolean visible;
    public TLGen_Peer peer;

    public static TLGen_CommunityPeer TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        final TLGen_CommunityPeer result = TLGen_CommunityPeer.constructor != constructor ? null : new TLGen_CommunityPeer();
        return TLdeserialize("communityPeer", result, stream, constructor, exception);
    }

    @Override
    public String getName() {
        return "communityPeer";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        flags = stream.readInt32(exception);
        can_view_history = hasFlag(flags, FLAG_2);
        if (hasFlag(flags, FLAG_0)) {
            visible = stream.readBool(exception);
        }
        peer = TLGen_Peer.TLdeserialize(stream, stream.readInt32(exception), exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_2, can_view_history);
        stream.writeInt32(flags);
        if (hasFlag(flags, FLAG_0)) {
            stream.writeBool(visible);
        }
        peer.serializeToStream(stream);
    }
}
