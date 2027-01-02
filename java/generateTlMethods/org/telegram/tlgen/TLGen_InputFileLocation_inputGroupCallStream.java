// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

public final class TLGen_InputFileLocation_inputGroupCallStream extends TLGen_InputFileLocation {
    public static final int constructor = 0x598a92a;

    public int flags;
    public TLGen_InputGroupCall call;
    public long time_ms;
    public int scale;
    public int video_channel;
    public int video_quality;

    @Override
    public String getName() {
        return "inputGroupCallStream";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        flags = stream.readInt32(exception);
        call = TLGen_InputGroupCall.TLdeserialize(stream, stream.readInt32(exception), exception);
        time_ms = stream.readInt64(exception);
        scale = stream.readInt32(exception);
        if (hasFlag(flags, FLAG_0)) {
            video_channel = stream.readInt32(exception);
            video_quality = stream.readInt32(exception);
        }
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeInt32(flags);
        call.serializeToStream(stream);
        stream.writeInt64(time_ms);
        stream.writeInt32(scale);
        if (hasFlag(flags, FLAG_0)) {
            stream.writeInt32(video_channel);
            stream.writeInt32(video_quality);
        }
    }
}
