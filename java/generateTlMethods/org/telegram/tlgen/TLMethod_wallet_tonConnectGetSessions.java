// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;

public final class TLMethod_wallet_tonConnectGetSessions extends TLMethod<TLGen_wallet_TonConnectSessions> {
    public static final int constructor = 0xa7ffb56e;

    @Override
    public String getName() {
        return "wallet.tonConnectGetSessions";
    }

    @Override
    public TLGen_wallet_TonConnectSessions deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLGen_wallet_TonConnectSessions.TLdeserialize(stream, constructor, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
    }
}
