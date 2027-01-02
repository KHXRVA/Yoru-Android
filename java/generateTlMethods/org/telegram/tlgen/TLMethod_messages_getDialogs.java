// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;

public final class TLMethod_messages_getDialogs extends TLMethod<TLGen_messages_Dialogs> {
    public static final int constructor = 0xa0f4cb4f;

    public int flags;
    public boolean exclude_pinned;
    public int folder_id;
    public int offset_date;
    public int offset_id;
    public TLGen_InputPeer offset_peer;
    public int limit;
    public long hash;

    @Override
    public String getName() {
        return "messages.getDialogs";
    }

    @Override
    public TLGen_messages_Dialogs deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLGen_messages_Dialogs.TLdeserialize(stream, constructor, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_0, exclude_pinned);
        stream.writeInt32(flags);
        if (hasFlag(flags, FLAG_1)) {
            stream.writeInt32(folder_id);
        }
        stream.writeInt32(offset_date);
        stream.writeInt32(offset_id);
        offset_peer.serializeToStream(stream);
        stream.writeInt32(limit);
        stream.writeInt64(hash);
    }
}
