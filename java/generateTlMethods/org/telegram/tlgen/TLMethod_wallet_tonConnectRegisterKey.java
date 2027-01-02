// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;

public final class TLMethod_wallet_tonConnectRegisterKey extends TLMethod<TLGen_wallet_TonConnectChallenge> {
    public static final int constructor = 0x338bcf1c;

    public long session_id;
    public String client_id;

    @Override
    public String getName() {
        return "wallet.tonConnectRegisterKey";
    }

    @Override
    public TLGen_wallet_TonConnectChallenge deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLGen_wallet_TonConnectChallenge.TLdeserialize(stream, constructor, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeInt64(session_id);
        stream.writeString(client_id);
    }
}
