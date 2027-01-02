// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

public class TLGen_MediaArea_inputMediaAreaChannelPost extends TLGen_MediaArea {
    public static final int constructor = 0x2271f2bf;

    public TLGen_InputChannel channel;
    public int msg_id;

    @Override
    public String getName() {
        return "inputMediaAreaChannelPost";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        coordinates = TLGen_MediaAreaCoordinates.TLdeserialize(stream, stream.readInt32(exception), exception);
        channel = TLGen_InputChannel.TLdeserialize(stream, stream.readInt32(exception), exception);
        msg_id = stream.readInt32(exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        coordinates.serializeToStream(stream);
        channel.serializeToStream(stream);
        stream.writeInt32(msg_id);
    }
}
