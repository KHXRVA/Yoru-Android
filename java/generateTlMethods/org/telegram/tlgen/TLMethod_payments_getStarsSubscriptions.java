// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;

public final class TLMethod_payments_getStarsSubscriptions extends TLMethod<TLGen_payments_StarsStatus> {
    public static final int constructor = 0x32512c5;

    private int flags;
    public boolean missing_balance;
    public TLGen_InputPeer peer;
    public String offset;

    @Override
    public String getName() {
        return "payments.getStarsSubscriptions";
    }

    @Override
    public TLGen_payments_StarsStatus deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLGen_payments_StarsStatus.TLdeserialize(stream, constructor, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_0, missing_balance);
        stream.writeInt32(flags);
        peer.serializeToStream(stream);
        stream.writeString(offset);
    }
}
