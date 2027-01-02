// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;

final class TLGen_InputUser_inputUserFromMessage_layer132 extends TLGen_InputUser_inputUserFromMessage {
    public static final int constructor = 0x2d117597;

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        peer = TLGen_InputPeer.TLdeserialize(stream, stream.readInt32(exception), exception);
        msg_id = stream.readInt32(exception);
        user_id = stream.readInt32(exception);
    }
}
