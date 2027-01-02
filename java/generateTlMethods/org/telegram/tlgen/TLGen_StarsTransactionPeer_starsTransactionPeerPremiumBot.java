// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.OutputSerializedData;

public final class TLGen_StarsTransactionPeer_starsTransactionPeerPremiumBot extends TLGen_StarsTransactionPeer {
    public static final int constructor = 0x250dbaf8;

    @Override
    public String getName() {
        return "starsTransactionPeerPremiumBot";
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
    }
}
