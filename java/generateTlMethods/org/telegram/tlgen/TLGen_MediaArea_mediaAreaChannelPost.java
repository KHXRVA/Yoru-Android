// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

public final class TLGen_MediaArea_mediaAreaChannelPost extends TLGen_MediaArea {
    public static final int constructor = 0x770416af;

    public long channel_id;
    public int msg_id;

    @Override
    public String getName() {
        return "mediaAreaChannelPost";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        coordinates = TLGen_MediaAreaCoordinates.TLdeserialize(stream, stream.readInt32(exception), exception);
        channel_id = stream.readInt64(exception);
        msg_id = stream.readInt32(exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        coordinates.serializeToStream(stream);
        stream.writeInt64(channel_id);
        stream.writeInt32(msg_id);
    }
}
