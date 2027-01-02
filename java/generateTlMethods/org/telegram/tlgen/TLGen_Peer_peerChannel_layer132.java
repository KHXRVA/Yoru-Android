// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;

final class TLGen_Peer_peerChannel_layer132 extends TLGen_Peer_peerChannel {
    public static final int constructor = 0xbddde532;

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        channel_id = stream.readInt32(exception);
    }
}
