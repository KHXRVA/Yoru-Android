// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;

public final class TLMethod_wallet_tonConnectNextEventId extends TLMethod<TLGen_TonConnectNextEventId> {
    public static final int constructor = 0x775d7244;

    public long session_id;

    @Override
    public String getName() {
        return "wallet.tonConnectNextEventId";
    }

    @Override
    public TLGen_TonConnectNextEventId deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLGen_TonConnectNextEventId.TLdeserialize(stream, constructor, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeInt64(session_id);
    }
}
