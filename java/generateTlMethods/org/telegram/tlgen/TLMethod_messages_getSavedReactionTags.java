// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;

public final class TLMethod_messages_getSavedReactionTags extends TLMethod<TLGen_messages_SavedReactionTags> {
    public static final int constructor = 0x3637e05b;

    private int flags;
    public TLGen_InputPeer peer;
    public long hash;

    @Override
    public String getName() {
        return "messages.getSavedReactionTags";
    }

    @Override
    public TLGen_messages_SavedReactionTags deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLGen_messages_SavedReactionTags.TLdeserialize(stream, constructor, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_0, peer != null);
        stream.writeInt32(flags);
        if (hasFlag(flags, FLAG_0)) {
            peer.serializeToStream(stream);
        }
        stream.writeInt64(hash);
    }
}
