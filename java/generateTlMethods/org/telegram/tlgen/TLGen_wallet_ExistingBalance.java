// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

public final class TLGen_wallet_ExistingBalance extends TLObject {
    public static final int constructor = 0xbde90a8d;

    private int flags;
    public boolean has_balance;
    public String url;

    public static TLGen_wallet_ExistingBalance TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        final TLGen_wallet_ExistingBalance result = TLGen_wallet_ExistingBalance.constructor != constructor ? null : new TLGen_wallet_ExistingBalance();
        return TLdeserialize("wallet.existingBalance", result, stream, constructor, exception);
    }

    @Override
    public String getName() {
        return "wallet.existingBalance";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        flags = stream.readInt32(exception);
        has_balance = hasFlag(flags, FLAG_0);
        url = stream.readString(exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_0, has_balance);
        stream.writeInt32(flags);
        stream.writeString(url);
    }
}
