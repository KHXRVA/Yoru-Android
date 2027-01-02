// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

public final class TLGen_wallet_NftAttribute extends TLObject {
    public static final int constructor = 0x4c1ef10e;

    public String trait_type;
    public String value;

    public static TLGen_wallet_NftAttribute TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        final TLGen_wallet_NftAttribute result = TLGen_wallet_NftAttribute.constructor != constructor ? null : new TLGen_wallet_NftAttribute();
        return TLdeserialize("wallet.nftAttribute", result, stream, constructor, exception);
    }

    @Override
    public String getName() {
        return "wallet.nftAttribute";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        trait_type = stream.readString(exception);
        value = stream.readString(exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeString(trait_type);
        stream.writeString(value);
    }
}
