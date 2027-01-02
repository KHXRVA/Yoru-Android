// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;

public final class TLMethod_messages_readHistory extends TLMethod<TLGen_messages_AffectedMessages> {
    public static final int constructor = 0xe306d3a;

    public TLGen_InputPeer peer;
    public int max_id;

    @Override
    public String getName() {
        return "messages.readHistory";
    }

    @Override
    public TLGen_messages_AffectedMessages deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLGen_messages_AffectedMessages.TLdeserialize(stream, constructor, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        peer.serializeToStream(stream);
        stream.writeInt32(max_id);
    }
}
