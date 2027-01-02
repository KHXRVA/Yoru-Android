// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;

public final class TLMethod_wallet_stake extends TLMethod<TLGen_wallet_StakingPrepared> {
    public static final int constructor = 0x321d6b4f;

    private int flags;
    public boolean stake_all;
    public long amount;

    @Override
    public String getName() {
        return "wallet.stake";
    }

    @Override
    public TLGen_wallet_StakingPrepared deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLGen_wallet_StakingPrepared.TLdeserialize(stream, constructor, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_0, stake_all);
        stream.writeInt32(flags);
        stream.writeInt64(amount);
    }
}
