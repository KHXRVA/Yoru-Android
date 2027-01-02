// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;

public final class TLMethod_wallet_tonConnectCreateSession extends TLMethod<TLGen_TonConnectSession> {
    public static final int constructor = 0xcc931046;

    public String dapp_client_id;
    public String manifest_url;

    @Override
    public String getName() {
        return "wallet.tonConnectCreateSession";
    }

    @Override
    public TLGen_TonConnectSession deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLGen_TonConnectSession.TLdeserialize(stream, constructor, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeString(dapp_client_id);
        stream.writeString(manifest_url);
    }
}
