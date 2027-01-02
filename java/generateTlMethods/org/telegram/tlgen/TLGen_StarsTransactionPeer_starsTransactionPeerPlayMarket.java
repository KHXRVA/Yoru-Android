// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.OutputSerializedData;

public final class TLGen_StarsTransactionPeer_starsTransactionPeerPlayMarket extends TLGen_StarsTransactionPeer {
    public static final int constructor = 0x7b560a0b;

    @Override
    public String getName() {
        return "starsTransactionPeerPlayMarket";
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
    }
}
