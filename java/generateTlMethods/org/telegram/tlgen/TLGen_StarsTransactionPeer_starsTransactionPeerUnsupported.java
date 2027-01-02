// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.OutputSerializedData;

public final class TLGen_StarsTransactionPeer_starsTransactionPeerUnsupported extends TLGen_StarsTransactionPeer {
    public static final int constructor = 0x95f2bfe4;

    @Override
    public String getName() {
        return "starsTransactionPeerUnsupported";
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
    }
}
