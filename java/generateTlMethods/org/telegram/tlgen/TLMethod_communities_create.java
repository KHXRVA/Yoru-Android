// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;

public final class TLMethod_communities_create extends TLMethod<TLGen_Updates> {
    public static final int constructor = 0xa63859ec;

    private int flags;
    public boolean hidden;
    public String title;
    public String about;
    public TLGen_InputPeer peer;

    @Override
    public String getName() {
        return "communities.create";
    }

    @Override
    public TLGen_Updates deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLGen_Updates.TLdeserialize(stream, constructor, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_1, hidden);
        flags = setFlag(flags, FLAG_0, about != null);
        stream.writeInt32(flags);
        stream.writeString(title);
        if (hasFlag(flags, FLAG_0)) {
            stream.writeString(about);
        }
        peer.serializeToStream(stream);
    }
}
