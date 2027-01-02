// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;

public final class TLMethod_payments_getStarsTransactions extends TLMethod<TLGen_payments_StarsStatus> {
    public static final int constructor = 0x69da4557;

    private int flags;
    public boolean inbound;
    public boolean outbound;
    public boolean ascending;
    public boolean ton;
    public String subscription_id;
    public TLGen_InputPeer peer;
    public String offset;
    public int limit;

    @Override
    public String getName() {
        return "payments.getStarsTransactions";
    }

    @Override
    public TLGen_payments_StarsStatus deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLGen_payments_StarsStatus.TLdeserialize(stream, constructor, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_0, inbound);
        flags = setFlag(flags, FLAG_1, outbound);
        flags = setFlag(flags, FLAG_2, ascending);
        flags = setFlag(flags, FLAG_4, ton);
        flags = setFlag(flags, FLAG_3, subscription_id != null);
        stream.writeInt32(flags);
        if (hasFlag(flags, FLAG_3)) {
            stream.writeString(subscription_id);
        }
        peer.serializeToStream(stream);
        stream.writeString(offset);
        stream.writeInt32(limit);
    }
}
