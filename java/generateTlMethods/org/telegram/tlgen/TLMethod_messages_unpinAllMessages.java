// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;

public final class TLMethod_messages_unpinAllMessages extends TLMethod<TLGen_messages_AffectedHistory> {
    public static final int constructor = 0x62dd747;

    private int flags;
    public TLGen_InputPeer peer;
    public int top_msg_id;
    public TLGen_InputPeer saved_peer_id;

    @Override
    public String getName() {
        return "messages.unpinAllMessages";
    }

    @Override
    public TLGen_messages_AffectedHistory deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLGen_messages_AffectedHistory.TLdeserialize(stream, constructor, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_1, saved_peer_id != null);
        stream.writeInt32(flags);
        peer.serializeToStream(stream);
        if (hasFlag(flags, FLAG_0)) {
            stream.writeInt32(top_msg_id);
        }
        if (hasFlag(flags, FLAG_1)) {
            saved_peer_id.serializeToStream(stream);
        }
    }
}
