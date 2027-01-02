// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

public final class TLGen_WalletState_walletStateEmpty extends TLGen_WalletState {
    public static final int constructor = 0x9cb9b2ec;

    private int flags;
    public boolean creating;

    @Override
    public String getName() {
        return "walletStateEmpty";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        flags = stream.readInt32(exception);
        creating = hasFlag(flags, FLAG_0);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_0, creating);
        stream.writeInt32(flags);
    }
}
