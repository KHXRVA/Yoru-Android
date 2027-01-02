// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

public final class TLGen_wallet_HolderDc extends TLObject {
    public static final int constructor = 0xf9d612ef;

    public int dc;
    public byte[] public_key;

    public static TLGen_wallet_HolderDc TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        final TLGen_wallet_HolderDc result = TLGen_wallet_HolderDc.constructor != constructor ? null : new TLGen_wallet_HolderDc();
        return TLdeserialize("wallet.holderDc", result, stream, constructor, exception);
    }

    @Override
    public String getName() {
        return "wallet.holderDc";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        dc = stream.readInt32(exception);
        public_key = stream.readByteArray(exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeInt32(dc);
        stream.writeByteArray(public_key);
    }
}
