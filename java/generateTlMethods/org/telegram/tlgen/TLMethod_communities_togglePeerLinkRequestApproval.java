// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLEnumObject;
import org.telegram.tgnet.TLMethod;

public final class TLMethod_communities_togglePeerLinkRequestApproval extends TLMethod<TLEnumObject<TLGen_Bool>> {
    public static final int constructor = 0x8c8219a8;

    private int flags;
    public boolean reject;
    public TLGen_InputChannel community;
    public TLGen_InputPeer peer;

    @Override
    public String getName() {
        return "communities.togglePeerLinkRequestApproval";
    }

    @Override
    public TLEnumObject<TLGen_Bool> deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLEnumObject.TLdeserialize(stream, constructor, exception, TLGen_Bool::TLdeserialize);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_0, reject);
        stream.writeInt32(flags);
        community.serializeToStream(stream);
        peer.serializeToStream(stream);
    }
}
