// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

public final class TLGen_ChannelAdminLogEventAction_channelAdminLogEventActionToggleAutotranslation extends TLGen_ChannelAdminLogEventAction {
    public static final int constructor = 0xc517f77e;

    public boolean new_value;

    @Override
    public String getName() {
        return "channelAdminLogEventActionToggleAutotranslation";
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
