// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;

import java.util.ArrayList;

public final class TLGen_wallet_UserAddresses extends TLObject {
    public static final int constructor = 0x928e7b55;

    public ArrayList<TLGen_WalletUserAddress> addresses = new ArrayList<>();
    public ArrayList<TLGen_User> users = new ArrayList<>();

    public static TLGen_wallet_UserAddresses TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        final TLGen_wallet_UserAddresses result = TLGen_wallet_UserAddresses.constructor != constructor ? null : new TLGen_wallet_UserAddresses();
        return TLdeserialize("wallet.userAddresses", result, stream, constructor, exception);
    }

    @Override
    public String getName() {
        return "wallet.userAddresses";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        addresses = Vector.deserialize(stream, TLGen_WalletUserAddress::TLdeserialize, exception);
        users = Vector.deserialize(stream, TLGen_User::TLdeserialize, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        Vector.serialize(stream, addresses);
        Vector.serialize(stream, users);
    }
}
