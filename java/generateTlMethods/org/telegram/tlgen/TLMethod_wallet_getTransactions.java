// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;

public final class TLMethod_wallet_getTransactions extends TLMethod<TLGen_wallet_Transactions> {
    public static final int constructor = 0xa8830a83;

    private int flags;
    public boolean inbound;
    public boolean outbound;
    public String offset;
    public int limit;

    @Override
    public String getName() {
        return "wallet.getTransactions";
    }

    @Override
    public TLGen_wallet_Transactions deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLGen_wallet_Transactions.TLdeserialize(stream, constructor, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_0, inbound);
        flags = setFlag(flags, FLAG_1, outbound);
        stream.writeInt32(flags);
        stream.writeString(offset);
        stream.writeInt32(limit);
    }
}
