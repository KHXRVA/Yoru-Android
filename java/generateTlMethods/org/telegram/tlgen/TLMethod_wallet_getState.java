// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;

public final class TLMethod_wallet_getState extends TLMethod<TLGen_WalletState> {
    public static final int constructor = 0xab83b33a;

    @Override
    public String getName() {
        return "wallet.getState";
    }

    @Override
    public TLGen_WalletState deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLGen_WalletState.TLdeserialize(stream, constructor, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
    }
}
