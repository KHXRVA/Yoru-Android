// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.Vector;

public final class TLMethod_messages_receivedQueue extends TLMethod<Vector<Vector.Long>> {
    public static final int constructor = 0x55a5bb66;

    public int max_qts;

    @Override
    public String getName() {
        return "messages.receivedQueue";
    }

    @Override
    public Vector<Vector.Long> deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return Vector.TLDeserializeLong(stream, constructor, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeInt32(max_qts);
    }
}
