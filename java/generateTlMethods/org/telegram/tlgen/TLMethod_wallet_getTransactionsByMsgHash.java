// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.Vector;

import java.util.ArrayList;

public final class TLMethod_wallet_getTransactionsByMsgHash extends TLMethod<TLGen_wallet_Transactions> {
    public static final int constructor = 0xa6bb795d;

    public ArrayList<String> msg_hash = new ArrayList<>();

    @Override
    public String getName() {
        return "wallet.getTransactionsByMsgHash";
    }

    @Override
    public TLGen_wallet_Transactions deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLGen_wallet_Transactions.TLdeserialize(stream, constructor, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        Vector.serializeString(stream, msg_hash);
    }
}
