// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;

final class TLGen_InputPeer_inputPeerUserFromMessage_layer132 extends TLGen_InputPeer_inputPeerUserFromMessage {
    public static final int constructor = 0x17bae2e6;

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        peer = TLGen_InputPeer.TLdeserialize(stream, stream.readInt32(exception), exception);
        msg_id = stream.readInt32(exception);
        user_id = stream.readInt32(exception);
    }
}
