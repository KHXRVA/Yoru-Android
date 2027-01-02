// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;

final class TLGen_InputChannel_inputChannelFromMessage_layer132 extends TLGen_InputChannel_inputChannelFromMessage {
    public static final int constructor = 0x2a286531;

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        peer = TLGen_InputPeer.TLdeserialize(stream, stream.readInt32(exception), exception);
        msg_id = stream.readInt32(exception);
        channel_id = stream.readInt32(exception);
    }
}
