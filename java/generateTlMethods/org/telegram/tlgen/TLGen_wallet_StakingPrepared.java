// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

public final class TLGen_wallet_StakingPrepared extends TLObject {
    public static final int constructor = 0x3ea23faf;

    public String destination;
    public long value;
    public byte[] body;

    public static TLGen_wallet_StakingPrepared TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        final TLGen_wallet_StakingPrepared result = TLGen_wallet_StakingPrepared.constructor != constructor ? null : new TLGen_wallet_StakingPrepared();
        return TLdeserialize("walletStakingPrepared", result, stream, constructor, exception);
    }

    @Override
    public String getName() {
        return "walletStakingPrepared";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        destination = stream.readString(exception);
        value = stream.readInt64(exception);
        body = stream.readByteArray(exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeString(destination);
        stream.writeInt64(value);
        stream.writeByteArray(body);
    }
}
