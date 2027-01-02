// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.Vector;

public final class TLMethod_messages_getMessageReadParticipants extends TLMethod<Vector<TLGen_ReadParticipantDate>> {
    public static final int constructor = 0x31c1c44f;

    public TLGen_InputPeer peer;
    public int msg_id;

    @Override
    public String getName() {
        return "messages.getMessageReadParticipants";
    }

    @Override
    public Vector<TLGen_ReadParticipantDate> deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return Vector.TLDeserialize(stream, constructor, exception, TLGen_ReadParticipantDate::TLdeserialize);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        peer.serializeToStream(stream);
        stream.writeInt32(msg_id);
    }
}
