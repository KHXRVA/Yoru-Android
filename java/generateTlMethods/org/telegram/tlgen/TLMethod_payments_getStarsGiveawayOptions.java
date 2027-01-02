// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.Vector;

public final class TLMethod_payments_getStarsGiveawayOptions extends TLMethod<Vector<TLGen_StarsGiveawayOption>> {
    public static final int constructor = 0xbd1efd3e;

    @Override
    public String getName() {
        return "payments.getStarsGiveawayOptions";
    }

    @Override
    public Vector<TLGen_StarsGiveawayOption> deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return Vector.TLDeserialize(stream, constructor, exception, TLGen_StarsGiveawayOption::TLdeserialize);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
    }
}
