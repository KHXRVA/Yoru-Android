// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

public final class TLGen_ChannelAdminLogEventAction_channelAdminLogEventActionChangeWallpaper extends TLGen_ChannelAdminLogEventAction {
    public static final int constructor = 0x31bb5d52;

    public TLGen_WallPaper prev_value;
    public TLGen_WallPaper new_value;

    @Override
    public String getName() {
        return "channelAdminLogEventActionChangeWallpaper";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        prev_value = TLGen_WallPaper.TLdeserialize(stream, stream.readInt32(exception), exception);
        new_value = TLGen_WallPaper.TLdeserialize(stream, stream.readInt32(exception), exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        prev_value.serializeToStream(stream);
        new_value.serializeToStream(stream);
    }
}
