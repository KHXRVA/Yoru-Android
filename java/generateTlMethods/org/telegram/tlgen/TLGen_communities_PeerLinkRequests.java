// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;

import java.util.ArrayList;

public final class TLGen_communities_PeerLinkRequests extends TLObject {
    public static final int constructor = 0x2244afad;

    private int flags;
    public int total_count;
    public ArrayList<TLGen_CommunityPeerRequest> requests = new ArrayList<>();
    public String next_offset;
    public ArrayList<TLGen_Chat> chats = new ArrayList<>();
    public ArrayList<TLGen_User> users = new ArrayList<>();

    public static TLGen_communities_PeerLinkRequests TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        final TLGen_communities_PeerLinkRequests result = TLGen_communities_PeerLinkRequests.constructor != constructor ? null : new TLGen_communities_PeerLinkRequests();
        return TLdeserialize("communities.peerLinkRequests", result, stream, constructor, exception);
    }

    @Override
    public String getName() {
        return "communities.peerLinkRequests";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        flags = stream.readInt32(exception);
        total_count = stream.readInt32(exception);
        requests = Vector.deserialize(stream, TLGen_CommunityPeerRequest::TLdeserialize, exception);
        if (hasFlag(flags, FLAG_0)) {
            next_offset = stream.readString(exception);
        }
        chats = Vector.deserialize(stream, TLGen_Chat::TLdeserialize, exception);
        users = Vector.deserialize(stream, TLGen_User::TLdeserialize, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_0, next_offset != null);
        stream.writeInt32(flags);
        stream.writeInt32(total_count);
        Vector.serialize(stream, requests);
        if (hasFlag(flags, FLAG_0)) {
            stream.writeString(next_offset);
        }
        Vector.serialize(stream, chats);
        Vector.serialize(stream, users);
    }
}
