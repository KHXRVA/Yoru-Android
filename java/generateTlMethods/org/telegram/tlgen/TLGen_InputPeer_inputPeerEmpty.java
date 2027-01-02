// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.OutputSerializedData;

public final class TLGen_InputPeer_inputPeerEmpty extends TLGen_InputPeer {
    public static final int constructor = 0x7f3b18ea;

    @Override
    public String getName() {
        return "inputPeerEmpty";
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
    }
}
