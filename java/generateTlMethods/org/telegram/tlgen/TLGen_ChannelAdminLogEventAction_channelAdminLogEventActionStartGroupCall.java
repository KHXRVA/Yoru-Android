// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

public final class TLGen_ChannelAdminLogEventAction_channelAdminLogEventActionStartGroupCall extends TLGen_ChannelAdminLogEventAction {
    public static final int constructor = 0x23209745;

    public TLGen_InputGroupCall call;

    @Override
    public String getName() {
        return "channelAdminLogEventActionStartGroupCall";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        call = TLGen_InputGroupCall.TLdeserialize(stream, stream.readInt32(exception), exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        call.serializeToStream(stream);
    }
}
