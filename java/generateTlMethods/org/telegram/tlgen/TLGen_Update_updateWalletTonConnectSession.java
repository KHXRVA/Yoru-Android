// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

public final class TLGen_Update_updateWalletTonConnectSession extends TLGen_Update {
    public static final int constructor = 0x50a38e0e;

    public TLGen_TonConnectSession session;

    @Override
    public String getName() {
        return "updateWalletTonConnectSession";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        session = TLGen_TonConnectSession.TLdeserialize(stream, stream.readInt32(exception), exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        session.serializeToStream(stream);
    }
}
