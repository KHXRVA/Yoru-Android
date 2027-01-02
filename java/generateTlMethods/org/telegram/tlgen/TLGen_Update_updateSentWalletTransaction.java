// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.tl.TL_wallet;

public final class TLGen_Update_updateSentWalletTransaction extends TLGen_Update {
    public static final int constructor = 0xb1434d4a;

    private int flags;
    public boolean gasless;
    public String msg_hash;
    public TL_wallet.walletTransaction transaction;

    @Override
    public String getName() {
        return "updateSentWalletTransaction";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        flags = stream.readInt32(exception);
        gasless = hasFlag(flags, FLAG_0);
        msg_hash = stream.readString(exception);
        if (hasFlag(flags, FLAG_1)) {
            transaction = TL_wallet.walletTransaction.TLdeserialize(stream, stream.readInt32(exception), exception);
        }
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_0, gasless);
        flags = setFlag(flags, FLAG_1, transaction != null);
        stream.writeInt32(flags);
        stream.writeString(msg_hash);
        if (hasFlag(flags, FLAG_1)) {
            transaction.serializeToStream(stream);
        }
    }
}
