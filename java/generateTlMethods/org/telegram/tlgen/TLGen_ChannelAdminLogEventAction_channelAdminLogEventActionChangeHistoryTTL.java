// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

public final class TLGen_ChannelAdminLogEventAction_channelAdminLogEventActionChangeHistoryTTL extends TLGen_ChannelAdminLogEventAction {
    public static final int constructor = 0x6e941a38;

    public int prev_value;
    public int new_value;

    @Override
    public String getName() {
        return "channelAdminLogEventActionChangeHistoryTTL";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        prev_value = stream.readInt32(exception);
        new_value = stream.readInt32(exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeInt32(prev_value);
        stream.writeInt32(new_value);
    }
}
