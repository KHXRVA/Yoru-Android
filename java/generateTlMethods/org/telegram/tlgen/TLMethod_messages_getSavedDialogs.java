// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;

public final class TLMethod_messages_getSavedDialogs extends TLMethod<TLGen_messages_SavedDialogs> {
    public static final int constructor = 0x1e91fc99;

    private int flags;
    public boolean exclude_pinned;
    public TLGen_InputPeer parent_peer;
    public int offset_date;
    public int offset_id;
    public TLGen_InputPeer offset_peer;
    public int limit;
    public long hash;

    @Override
    public String getName() {
        return "messages.getSavedDialogs";
    }

    @Override
    public TLGen_messages_SavedDialogs deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLGen_messages_SavedDialogs.TLdeserialize(stream, constructor, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_0, exclude_pinned);
        flags = setFlag(flags, FLAG_1, parent_peer != null);
        stream.writeInt32(flags);
        if (hasFlag(flags, FLAG_1)) {
            parent_peer.serializeToStream(stream);
        }
        stream.writeInt32(offset_date);
        stream.writeInt32(offset_id);
        offset_peer.serializeToStream(stream);
        stream.writeInt32(limit);
        stream.writeInt64(hash);
    }
}
