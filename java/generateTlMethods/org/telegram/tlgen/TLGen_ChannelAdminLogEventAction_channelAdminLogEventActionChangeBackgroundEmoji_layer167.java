// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

public final class TLGen_ChannelAdminLogEventAction_channelAdminLogEventActionChangeBackgroundEmoji_layer167 extends TLGen_ChannelAdminLogEventAction {
    public static final int constructor = 0x445fc434;

    public long prev_value;
    public long new_value;

    @Override
    public String getName() {
        return "channelAdminLogEventActionChangeBackgroundEmoji";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        prev_value = stream.readInt64(exception);
        new_value = stream.readInt64(exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeInt64(prev_value);
        stream.writeInt64(new_value);
    }
}
