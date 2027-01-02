// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLEnumObject;
import org.telegram.tgnet.TLMethod;

public final class TLMethod_communities_toggleAllPeerLinkRequestApproval extends TLMethod<TLEnumObject<TLGen_Bool>> {
    public static final int constructor = 0xbfe3dd3d;

    private int flags;
    public boolean reject;
    public TLGen_InputChannel community;

    @Override
    public String getName() {
        return "communities.toggleAllPeerLinkRequestApproval";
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
    }
}
