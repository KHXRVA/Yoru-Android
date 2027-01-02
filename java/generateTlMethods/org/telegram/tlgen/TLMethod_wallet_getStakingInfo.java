// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.tl.TL_wallet;

public final class TLMethod_wallet_getStakingInfo extends TLMethod<TL_wallet.walletStakingInfo> {
    public static final int constructor = 0xa75d90fb;

    @Override
    public String getName() {
        return "wallet.getStakingInfo";
    }

    @Override
    public TL_wallet.walletStakingInfo deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TL_wallet.walletStakingInfo.TLdeserialize(stream, constructor, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
    }
}
