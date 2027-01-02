// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.Vector;

public final class TLMethod_messages_receivedMessages extends TLMethod<Vector<TLGen_ReceivedNotifyMessage>> {
    public static final int constructor = 0x5a954c0;

    public int max_id;

    @Override
    public String getName() {
        return "messages.receivedMessages";
    }

    @Override
    public Vector<TLGen_ReceivedNotifyMessage> deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return Vector.TLDeserialize(stream, constructor, exception, TLGen_ReceivedNotifyMessage::TLdeserialize);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeInt32(max_id);
    }
}
