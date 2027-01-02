// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;

public final class TLMethod_payments_getSuggestedStarRefBots extends TLMethod<TLGen_payments_SuggestedStarRefBots> {
    public static final int constructor = 0xd6b48f7;

    private int flags;
    public boolean order_by_revenue;
    public boolean order_by_date;
    public TLGen_InputPeer peer;
    public String offset;
    public int limit;

    @Override
    public String getName() {
        return "payments.getSuggestedStarRefBots";
    }

    @Override
    public TLGen_payments_SuggestedStarRefBots deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLGen_payments_SuggestedStarRefBots.TLdeserialize(stream, constructor, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_0, order_by_revenue);
        flags = setFlag(flags, FLAG_1, order_by_date);
        stream.writeInt32(flags);
        peer.serializeToStream(stream);
        stream.writeString(offset);
        stream.writeInt32(limit);
    }
}
