// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

public final class TLGen_ChannelAdminLogEventAction_channelAdminLogEventActionTogglePreHistoryHidden extends TLGen_ChannelAdminLogEventAction {
    public static final int constructor = 0x5f5c95f1;

    public boolean new_value;

    @Override
    public String getName() {
        return "channelAdminLogEventActionTogglePreHistoryHidden";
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
