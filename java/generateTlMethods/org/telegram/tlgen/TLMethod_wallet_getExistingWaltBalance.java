// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;

public final class TLMethod_wallet_getExistingWaltBalance extends TLMethod<TLGen_wallet_ExistingBalance> {
    public static final int constructor = 0x691f4360;

    @Override
    public String getName() {
        return "wallet.getExistingWaltBalance";
    }

    @Override
    public TLGen_wallet_ExistingBalance deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLGen_wallet_ExistingBalance.TLdeserialize(stream, constructor, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
    }
}
