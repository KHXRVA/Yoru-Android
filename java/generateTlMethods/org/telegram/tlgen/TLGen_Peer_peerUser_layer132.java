// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;

final class TLGen_Peer_peerUser_layer132 extends TLGen_Peer_peerUser {
    public static final int constructor = 0x9db1bc6d;

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        user_id = stream.readInt32(exception);
    }
}
