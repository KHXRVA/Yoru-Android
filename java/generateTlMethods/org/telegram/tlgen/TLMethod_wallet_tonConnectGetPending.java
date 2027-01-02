// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;

public final class TLMethod_wallet_tonConnectGetPending extends TLMethod<TLGen_wallet_TonConnectPending> {
    public static final int constructor = 0x11aee065;

    private int flags;
    public String dapp_client_id;
    public Long session_id;

    @Override
    public String getName() {
        return "wallet.tonConnectGetPending";
    }

    @Override
    public TLGen_wallet_TonConnectPending deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLGen_wallet_TonConnectPending.TLdeserialize(stream, constructor, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_0, dapp_client_id != null);
        flags = setFlag(flags, FLAG_1, session_id != null);
        stream.writeInt32(flags);
        if (hasFlag(flags, FLAG_0)) {
            stream.writeString(dapp_client_id);
        }
        if (hasFlag(flags, FLAG_1)) {
            stream.writeInt64(session_id);
        }
    }
}
