// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;

public final class TLMethod_wallet_unstake extends TLMethod<TLGen_wallet_StakingPrepared> {
    public static final int constructor = 0xf46f432c;

    private int flags;
    public boolean withdraw_all;
    public long amount;

    @Override
    public String getName() {
        return "wallet.unstake";
    }

    @Override
    public TLGen_wallet_StakingPrepared deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLGen_wallet_StakingPrepared.TLdeserialize(stream, constructor, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_0, withdraw_all);
        stream.writeInt32(flags);
        stream.writeInt64(amount);
    }
}
