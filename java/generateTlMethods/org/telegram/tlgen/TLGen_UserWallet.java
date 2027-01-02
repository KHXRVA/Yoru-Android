// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

public final class TLGen_UserWallet extends TLObject {
    public static final int constructor = 0x454d2737;

    private int flags;
    public String address;
    public long balance;
    public byte[] public_key;
    public byte[] state_init;

    public static TLGen_UserWallet TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        final TLGen_UserWallet result = TLGen_UserWallet.constructor != constructor ? null : new TLGen_UserWallet();
        return TLdeserialize("userWallet", result, stream, constructor, exception);
    }

    @Override
    public String getName() {
        return "userWallet";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        flags = stream.readInt32(exception);
        address = stream.readString(exception);
        balance = stream.readInt64(exception);
        if (hasFlag(flags, FLAG_0)) {
            public_key = stream.readByteArray(exception);
            state_init = stream.readByteArray(exception);
        }
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_0, public_key != null);
        stream.writeInt32(flags);
        stream.writeString(address);
        stream.writeInt64(balance);
        if (hasFlag(flags, FLAG_0)) {
            stream.writeByteArray(public_key);
            stream.writeByteArray(state_init);
        }
    }
}
