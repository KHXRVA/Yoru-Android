// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;

public final class TLMethod_communities_toggleCommunityCollapsedInDialogs extends TLMethod<TLGen_Updates> {
    public static final int constructor = 0xd766e3ea;

    private int flags;
    public boolean collapsed;
    public TLGen_InputChannel community;

    @Override
    public String getName() {
        return "communities.toggleCommunityCollapsedInDialogs";
    }

    @Override
    public TLGen_Updates deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLGen_Updates.TLdeserialize(stream, constructor, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_0, collapsed);
        stream.writeInt32(flags);
        community.serializeToStream(stream);
    }
}
