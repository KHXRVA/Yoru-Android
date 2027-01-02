// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLRPC;

public final class TLGen_ChannelAdminLogEventAction_channelAdminLogEventActionChangeProfilePeerColor extends TLGen_ChannelAdminLogEventAction {
    public static final int constructor = 0x5e477b25;

    public TLRPC.PeerColor prev_value;
    public TLRPC.PeerColor new_value;

    @Override
    public String getName() {
        return "channelAdminLogEventActionChangeProfilePeerColor";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        prev_value = TLRPC.PeerColor.TLdeserialize(stream, stream.readInt32(exception), exception);
        new_value = TLRPC.PeerColor.TLdeserialize(stream, stream.readInt32(exception), exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        prev_value.serializeToStream(stream);
        new_value.serializeToStream(stream);
    }
}
