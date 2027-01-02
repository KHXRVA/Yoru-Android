// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.OutputSerializedData;

public final class TLGen_InputPeer_inputPeerSelf extends TLGen_InputPeer {
    public static final int constructor = 0x7da07ec9;

    @Override
    public String getName() {
        return "inputPeerSelf";
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
    }
}
