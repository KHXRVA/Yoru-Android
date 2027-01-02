// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.OutputSerializedData;

public final class TLGen_StarsTransactionPeer_starsTransactionPeerAPI extends TLGen_StarsTransactionPeer {
    public static final int constructor = 0xf9677aad;

    @Override
    public String getName() {
        return "starsTransactionPeerAPI";
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
    }
}
