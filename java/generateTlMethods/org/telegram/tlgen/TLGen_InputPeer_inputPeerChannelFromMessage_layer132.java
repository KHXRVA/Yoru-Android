// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;

final class TLGen_InputPeer_inputPeerChannelFromMessage_layer132 extends TLGen_InputPeer_inputPeerChannelFromMessage {
    public static final int constructor = 0x9c95f7bb;

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        peer = TLGen_InputPeer.TLdeserialize(stream, stream.readInt32(exception), exception);
        msg_id = stream.readInt32(exception);
        channel_id = stream.readInt32(exception);
    }
}
