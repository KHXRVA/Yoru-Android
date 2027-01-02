// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

public final class TLGen_ChannelAdminLogEvent extends TLObject {
    public static final int constructor = 0x1fad68cd;

    public long id;
    public int date;
    public long user_id;
    public TLGen_ChannelAdminLogEventAction action;

    public static TLGen_ChannelAdminLogEvent TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        final TLGen_ChannelAdminLogEvent result = TLGen_ChannelAdminLogEvent.constructor != constructor ? null : new TLGen_ChannelAdminLogEvent();
        return TLdeserialize("channelAdminLogEvent", result, stream, constructor, exception);
    }

    @Override
    public String getName() {
        return "channelAdminLogEvent";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        id = stream.readInt64(exception);
        date = stream.readInt32(exception);
        user_id = stream.readInt64(exception);
        action = TLGen_ChannelAdminLogEventAction.TLdeserialize(stream, stream.readInt32(exception), exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeInt64(id);
        stream.writeInt32(date);
        stream.writeInt64(user_id);
        action.serializeToStream(stream);
    }
}
