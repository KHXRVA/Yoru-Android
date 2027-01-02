// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;

public final class TLMethod_wallet_replaceWallet extends TLMethod<TLGen_WalletState> {
    public static final int constructor = 0xd8c72eec;

    private int flags;
    public TLGen_InputWalletReplacement wallet;
    public TLGen_InputCheckPasswordSRP password;

    @Override
    public String getName() {
        return "wallet.replaceWallet";
    }

    @Override
    public TLGen_WalletState deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLGen_WalletState.TLdeserialize(stream, constructor, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_0, password != null);
        stream.writeInt32(flags);
        wallet.serializeToStream(stream);
        if (hasFlag(flags, FLAG_0)) {
            password.serializeToStream(stream);
        }
    }
}
