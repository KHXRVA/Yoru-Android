// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;

public final class TLMethod_communities_getPeerLinkRequests extends TLMethod<TLGen_communities_PeerLinkRequests> {
    public static final int constructor = 0x93773344;

    public TLGen_InputChannel community;
    public String offset;
    public int limit;

    @Override
    public String getName() {
        return "communities.getPeerLinkRequests";
    }

    @Override
    public TLGen_communities_PeerLinkRequests deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLGen_communities_PeerLinkRequests.TLdeserialize(stream, constructor, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        community.serializeToStream(stream);
        stream.writeString(offset);
        stream.writeInt32(limit);
    }
}
