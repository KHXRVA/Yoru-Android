// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.Vector;

public final class TLMethod_messages_getSplitRanges extends TLMethod<Vector<TLGen_MessageRange>> {
    public static final int constructor = 0x1cff7e08;

    @Override
    public String getName() {
        return "messages.getSplitRanges";
    }

    @Override
    public Vector<TLGen_MessageRange> deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return Vector.TLDeserialize(stream, constructor, exception, TLGen_MessageRange::TLdeserialize);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
    }
}
