// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.OutputSerializedData;

public final class TLGen_help_PeerColors_peerColorsNotModified extends TLGen_help_PeerColors {
    public static final int constructor = 0x2ba1f5ce;

    @Override
    public String getName() {
        return "help.peerColorsNotModified";
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
    }
}
