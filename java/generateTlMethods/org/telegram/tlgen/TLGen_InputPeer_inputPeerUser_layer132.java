// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;

final class TLGen_InputPeer_inputPeerUser_layer132 extends TLGen_InputPeer_inputPeerUser {
    public static final int constructor = 0x7b8e7de6;

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        user_id = stream.readInt32(exception);
        access_hash = stream.readInt64(exception);
    }
}
