// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;

final class TLGen_Peer_peerChat_layer132 extends TLGen_Peer_peerChat {
    public static final int constructor = 0xbad0e5bb;

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        chat_id = stream.readInt32(exception);
    }
}
