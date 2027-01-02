// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

public final class TLGen_Update_updateWalletState extends TLGen_Update {
    public static final int constructor = 0x6ac3f2aa;

    public TLGen_WalletState state;

    @Override
    public String getName() {
        return "updateWalletState";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        state = TLGen_WalletState.TLdeserialize(stream, stream.readInt32(exception), exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        state.serializeToStream(stream);
    }
}
