// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

public final class TLGen_ChannelAdminLogEventAction_channelAdminLogEventActionToggleGroupCallSetting extends TLGen_ChannelAdminLogEventAction {
    public static final int constructor = 0x56d6a247;

    public boolean join_muted;

    @Override
    public String getName() {
        return "channelAdminLogEventActionToggleGroupCallSetting";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        join_muted = stream.readBool(exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeBool(join_muted);
    }
}
