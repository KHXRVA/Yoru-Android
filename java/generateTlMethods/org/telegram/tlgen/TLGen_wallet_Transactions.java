// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;
import org.telegram.tgnet.tl.TL_wallet;

import java.util.ArrayList;

public final class TLGen_wallet_Transactions extends TLObject {
    public static final int constructor = 0x4322d5a5;

    private int flags;
    public long balance;
    public ArrayList<TL_wallet.walletTransaction> transactions = new ArrayList<>();
    public String next_offset;
    public ArrayList<TLGen_Chat> chats = new ArrayList<>();
    public ArrayList<TLGen_User> users = new ArrayList<>();

    public static TLGen_wallet_Transactions TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        final TLGen_wallet_Transactions result = TLGen_wallet_Transactions.constructor != constructor ? null : new TLGen_wallet_Transactions();
        return TLdeserialize("wallet.transactions", result, stream, constructor, exception);
    }

    @Override
    public String getName() {
        return "wallet.transactions";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        flags = stream.readInt32(exception);
        balance = stream.readInt64(exception);
        transactions = Vector.deserialize(stream, TL_wallet.walletTransaction::TLdeserialize, exception);
        if (hasFlag(flags, FLAG_0)) {
            next_offset = stream.readString(exception);
        }
        chats = Vector.deserialize(stream, TLGen_Chat::TLdeserialize, exception);
        users = Vector.deserialize(stream, TLGen_User::TLdeserialize, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_0, next_offset != null);
        stream.writeInt32(flags);
        stream.writeInt64(balance);
        Vector.serialize(stream, transactions);
        if (hasFlag(flags, FLAG_0)) {
            stream.writeString(next_offset);
        }
        Vector.serialize(stream, chats);
        Vector.serialize(stream, users);
    }
}
