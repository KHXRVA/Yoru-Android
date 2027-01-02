// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

public final class TLGen_Update_updateWalletGaslessInfo extends TLGen_Update {
    public static final int constructor = 0xa8ae1cac;

    private int flags;
    public boolean available;
    public int left;
    public int reset_at;
    public long min_amount;
    public String relayer_address;

    @Override
    public String getName() {
        return "updateWalletGaslessInfo";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        flags = stream.readInt32(exception);
        available = hasFlag(flags, FLAG_0);
        left = stream.readInt32(exception);
        reset_at = stream.readInt32(exception);
        min_amount = stream.readInt64(exception);
        relayer_address = stream.readString(exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_0, available);
        stream.writeInt32(flags);
        stream.writeInt32(left);
        stream.writeInt32(reset_at);
        stream.writeInt64(min_amount);
        stream.writeString(relayer_address);
    }
}
