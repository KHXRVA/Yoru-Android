// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.OutputSerializedData;

public final class TLGen_StarsTransactionPeer_starsTransactionPeerAppStore extends TLGen_StarsTransactionPeer {
    public static final int constructor = 0xb457b375;

    @Override
    public String getName() {
        return "starsTransactionPeerAppStore";
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
    }
}
