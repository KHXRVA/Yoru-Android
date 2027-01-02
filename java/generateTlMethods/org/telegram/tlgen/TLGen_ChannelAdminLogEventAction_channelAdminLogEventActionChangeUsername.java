// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

public final class TLGen_ChannelAdminLogEventAction_channelAdminLogEventActionChangeUsername extends TLGen_ChannelAdminLogEventAction {
    public static final int constructor = 0x6a4afc38;

    public String prev_value;
    public String new_value;

    @Override
    public String getName() {
        return "channelAdminLogEventActionChangeUsername";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        prev_value = stream.readString(exception);
        new_value = stream.readString(exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeString(prev_value);
        stream.writeString(new_value);
    }
}
