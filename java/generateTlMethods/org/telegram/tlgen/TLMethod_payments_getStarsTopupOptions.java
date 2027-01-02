// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.Vector;

public final class TLMethod_payments_getStarsTopupOptions extends TLMethod<Vector<TLGen_StarsTopupOption>> {
    public static final int constructor = 0xc00ec7d3;

    @Override
    public String getName() {
        return "payments.getStarsTopupOptions";
    }

    @Override
    public Vector<TLGen_StarsTopupOption> deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return Vector.TLDeserialize(stream, constructor, exception, TLGen_StarsTopupOption::TLdeserialize);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
    }
}
