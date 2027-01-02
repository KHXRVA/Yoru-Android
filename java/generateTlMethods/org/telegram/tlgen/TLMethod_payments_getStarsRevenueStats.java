// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;

public final class TLMethod_payments_getStarsRevenueStats extends TLMethod<TLGen_payments_StarsRevenueStats> {
    public static final int constructor = 0xd91ffad6;

    private int flags;
    public boolean dark;
    public boolean ton;
    public TLGen_InputPeer peer;

    @Override
    public String getName() {
        return "payments.getStarsRevenueStats";
    }

    @Override
    public TLGen_payments_StarsRevenueStats deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLGen_payments_StarsRevenueStats.TLdeserialize(stream, constructor, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_0, dark);
        flags = setFlag(flags, FLAG_1, ton);
        stream.writeInt32(flags);
        peer.serializeToStream(stream);
    }
}
