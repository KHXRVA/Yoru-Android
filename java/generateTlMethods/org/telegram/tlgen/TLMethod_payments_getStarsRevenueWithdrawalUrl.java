// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;

public final class TLMethod_payments_getStarsRevenueWithdrawalUrl extends TLMethod<TLGen_payments_StarsRevenueWithdrawalUrl> {
    public static final int constructor = 0x2433dc92;

    public int flags;
    public boolean ton;
    public TLGen_InputPeer peer;
    public long amount;
    public TLGen_InputCheckPasswordSRP password;

    @Override
    public String getName() {
        return "payments.getStarsRevenueWithdrawalUrl";
    }

    @Override
    public TLGen_payments_StarsRevenueWithdrawalUrl deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLGen_payments_StarsRevenueWithdrawalUrl.TLdeserialize(stream, constructor, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_0, ton);
        stream.writeInt32(flags);
        peer.serializeToStream(stream);
        if (hasFlag(flags, FLAG_1)) {
            stream.writeInt64(amount);
        }
        password.serializeToStream(stream);
    }
}
