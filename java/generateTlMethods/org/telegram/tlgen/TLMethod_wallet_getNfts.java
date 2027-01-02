// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;

public final class TLMethod_wallet_getNfts extends TLMethod<TLGen_wallet_NftItems> {
    public static final int constructor = 0x8c12f3a4;

    public String offset;
    public int limit;

    @Override
    public String getName() {
        return "wallet.getNfts";
    }

    @Override
    public TLGen_wallet_NftItems deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLGen_wallet_NftItems.TLdeserialize(stream, constructor, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeString(offset);
        stream.writeInt32(limit);
    }
}
