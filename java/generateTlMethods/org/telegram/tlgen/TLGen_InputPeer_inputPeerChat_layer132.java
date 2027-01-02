// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;

final class TLGen_InputPeer_inputPeerChat_layer132 extends TLGen_InputPeer_inputPeerChat {
    public static final int constructor = 0x179be863;

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        chat_id = stream.readInt32(exception);
    }
}
