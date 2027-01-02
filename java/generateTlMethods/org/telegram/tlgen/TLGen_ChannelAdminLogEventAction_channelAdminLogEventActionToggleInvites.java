// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

public final class TLGen_ChannelAdminLogEventAction_channelAdminLogEventActionToggleInvites extends TLGen_ChannelAdminLogEventAction {
    public static final int constructor = 0x1b7907ae;

    public boolean new_value;

    @Override
    public String getName() {
        return "channelAdminLogEventActionToggleInvites";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        new_value = stream.readBool(exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeBool(new_value);
    }
}
