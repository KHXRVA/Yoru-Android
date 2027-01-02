// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

public final class TLGen_ChannelAdminLogEventAction_channelAdminLogEventActionToggleSignatureProfiles extends TLGen_ChannelAdminLogEventAction {
    public static final int constructor = 0x60a79c79;

    public boolean value;

    @Override
    public String getName() {
        return "channelAdminLogEventActionToggleSignatureProfiles";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        value = stream.readBool(exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeBool(value);
    }
}
