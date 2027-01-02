// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;

public final class TLMethod_messages_deleteTopicHistory extends TLMethod<TLGen_messages_AffectedHistory> {
    public static final int constructor = 0xd2816f10;

    public TLGen_InputPeer peer;
    public int top_msg_id;

    @Override
    public String getName() {
        return "messages.deleteTopicHistory";
    }

    @Override
    public TLGen_messages_AffectedHistory deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLGen_messages_AffectedHistory.TLdeserialize(stream, constructor, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        peer.serializeToStream(stream);
        stream.writeInt32(top_msg_id);
    }
}
