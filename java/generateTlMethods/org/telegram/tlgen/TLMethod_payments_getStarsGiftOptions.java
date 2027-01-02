// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.Vector;

public final class TLMethod_payments_getStarsGiftOptions extends TLMethod<Vector<TLGen_StarsGiftOption>> {
    public static final int constructor = 0xd3c96bc8;

    private int flags;
    public TLGen_InputUser user_id;

    @Override
    public String getName() {
        return "payments.getStarsGiftOptions";
    }

    @Override
    public Vector<TLGen_StarsGiftOption> deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return Vector.TLDeserialize(stream, constructor, exception, TLGen_StarsGiftOption::TLdeserialize);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_0, user_id != null);
        stream.writeInt32(flags);
        if (hasFlag(flags, FLAG_0)) {
            user_id.serializeToStream(stream);
        }
    }
}
