// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

public final class TLGen_WalletUserAddress extends TLObject {
    public static final int constructor = 0xfe78eecc;

    private int flags;
    public long user_id;
    public String address;
    public byte[] public_key;

    public static TLGen_WalletUserAddress TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        final TLGen_WalletUserAddress result = TLGen_WalletUserAddress.constructor != constructor ? null : new TLGen_WalletUserAddress();
        return TLdeserialize("walletUserAddress", result, stream, constructor, exception);
    }

    @Override
    public String getName() {
        return "walletUserAddress";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        flags = stream.readInt32(exception);
        if (hasFlag(flags, FLAG_0)) {
            user_id = stream.readInt64(exception);
        }
        address = stream.readString(exception);
        public_key = stream.readByteArray(exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_0, user_id != 0);
        stream.writeInt32(flags);
        if (hasFlag(flags, FLAG_0)) {
            stream.writeInt64(user_id);
        }
        stream.writeString(address);
        stream.writeByteArray(public_key);
    }
}
