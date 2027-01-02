// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;

final class TLGen_InputPeer_inputPeerChannel_layer132 extends TLGen_InputPeer_inputPeerChannel {
    public static final int constructor = 0x20adaef8;

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        channel_id = stream.readInt32(exception);
        access_hash = stream.readInt64(exception);
    }
}
