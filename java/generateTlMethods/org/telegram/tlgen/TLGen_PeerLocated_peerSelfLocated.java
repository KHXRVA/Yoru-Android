// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

public final class TLGen_PeerLocated_peerSelfLocated extends TLGen_PeerLocated {
    public static final int constructor = 0xf8ec284b;

    public int expires;

    @Override
    public String getName() {
        return "peerSelfLocated";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        expires = stream.readInt32(exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeInt32(expires);
    }
}
