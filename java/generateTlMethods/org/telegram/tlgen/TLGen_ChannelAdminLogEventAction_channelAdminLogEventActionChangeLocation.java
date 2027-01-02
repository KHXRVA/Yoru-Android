// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

public final class TLGen_ChannelAdminLogEventAction_channelAdminLogEventActionChangeLocation extends TLGen_ChannelAdminLogEventAction {
    public static final int constructor = 0xe6b76ae;

    public TLGen_ChannelLocation prev_value;
    public TLGen_ChannelLocation new_value;

    @Override
    public String getName() {
        return "channelAdminLogEventActionChangeLocation";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        prev_value = TLGen_ChannelLocation.TLdeserialize(stream, stream.readInt32(exception), exception);
        new_value = TLGen_ChannelLocation.TLdeserialize(stream, stream.readInt32(exception), exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        prev_value.serializeToStream(stream);
        new_value.serializeToStream(stream);
    }
}
