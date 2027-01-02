// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

public final class TLGen_ChannelAdminLogEventAction_channelAdminLogEventActionChangeAvailableReactions extends TLGen_ChannelAdminLogEventAction {
    public static final int constructor = 0xbe4e0ef8;

    public TLGen_ChatReactions prev_value;
    public TLGen_ChatReactions new_value;

    @Override
    public String getName() {
        return "channelAdminLogEventActionChangeAvailableReactions";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        prev_value = TLGen_ChatReactions.TLdeserialize(stream, stream.readInt32(exception), exception);
        new_value = TLGen_ChatReactions.TLdeserialize(stream, stream.readInt32(exception), exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        prev_value.serializeToStream(stream);
        new_value.serializeToStream(stream);
    }
}
