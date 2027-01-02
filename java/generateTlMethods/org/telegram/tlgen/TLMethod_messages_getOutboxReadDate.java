// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;

public final class TLMethod_messages_getOutboxReadDate extends TLMethod<TLGen_OutboxReadDate> {
    public static final int constructor = 0x8c4bfe5d;

    public TLGen_InputPeer peer;
    public int msg_id;

    @Override
    public String getName() {
        return "messages.getOutboxReadDate";
    }

    @Override
    public TLGen_OutboxReadDate deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLGen_OutboxReadDate.TLdeserialize(stream, constructor, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        peer.serializeToStream(stream);
        stream.writeInt32(msg_id);
    }
}
